import ghidra.app.script.GhidraScript;
import ghidra.app.decompiler.*;
import ghidra.program.model.address.*;
import ghidra.program.model.listing.*;
import ghidra.app.cmd.disassemble.DisassembleCommand;
import ghidra.app.cmd.function.CreateFunctionCmd;
import java.io.*;
import java.util.*;

public class DecompList extends GhidraScript {
  public void run() throws Exception {
    String[] a = getScriptArgs();
    String listFile = a[0]; String outDir = a[1];
    List<String[]> items = new ArrayList<>();
    BufferedReader br = new BufferedReader(new FileReader(listFile));
    String l; while ((l = br.readLine()) != null) { l=l.trim(); if (l.isEmpty()) continue; items.add(l.split("\\s+")); }
    br.close();
    AddressFactory af = currentProgram.getAddressFactory();
    // pass 1: disassemble + create functions
    for (String[] it : items) {
      Address ad = af.getAddress(it[0]);
      DisassembleCommand dc = new DisassembleCommand(ad, null, true);
      dc.applyTo(currentProgram, monitor);
      Function f0 = getFunctionAt(ad);
      if (f0 == null) {
        CreateFunctionCmd cf = new CreateFunctionCmd(ad);
        cf.applyTo(currentProgram, monitor);
        f0 = getFunctionAt(ad);
      } else {
        CreateFunctionCmd.fixupFunctionBody(currentProgram, f0, monitor);
      }
      if (f0 != null && (it[1].equals("__stack_chk_fail") || it[1].equals("panic") || it[1].equals("do_exit"))) f0.setNoReturn(true);
    }
    // pass 2: decompile those flagged 'D'
    DecompInterface di = new DecompInterface();
    DecompileOptions opt = new DecompileOptions();
    di.setOptions(opt);
    di.openProgram(currentProgram);
    for (String[] it : items) {
      if (it.length < 3 || !it[2].equals("D")) continue;
      Address ad = af.getAddress(it[0]);
      Function f = getFunctionAt(ad);
      String nm = it[1];
      PrintWriter pw = new PrintWriter(new FileWriter(outDir + "/" + it[0] + "_" + nm + ".c"));
      if (f == null) { pw.println("/* no function */"); pw.close(); continue; }
      DecompileResults r = di.decompileFunction(f, 120, monitor);
      pw.println("/* " + nm + " @ " + it[0] + " body " + f.getBody().getMinAddress() + "-" + f.getBody().getMaxAddress() + " */");
      if (r.decompileCompleted()) pw.println(r.getDecompiledFunction().getC());
      else pw.println("/* FAILED: " + r.getErrorMessage() + " */");
      pw.close();
    }
    di.dispose();
  }
}
