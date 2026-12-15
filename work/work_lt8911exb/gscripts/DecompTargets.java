import ghidra.app.script.GhidraScript;
import ghidra.app.decompiler.*;
import ghidra.program.model.address.*;
import ghidra.program.model.listing.*;
import ghidra.app.cmd.disassemble.DisassembleCommand;
import ghidra.app.cmd.function.CreateFunctionCmd;
import java.io.*;
import java.util.*;
public class DecompTargets extends GhidraScript {
  public void run() throws Exception {
    String[] a = getScriptArgs();
    List<String[]> t = new ArrayList<>();
    BufferedReader br = new BufferedReader(new FileReader(a[0]));
    String l; while((l=br.readLine())!=null){ String[] p=l.trim().split("\\s+"); if(p.length>=2) t.add(p);} br.close();
    AddressSpace sp = currentProgram.getAddressFactory().getDefaultAddressSpace();
    for(String[] p: t){
      Address ad = sp.getAddress(Long.parseUnsignedLong(p[0],16));
      new DisassembleCommand(ad,null,true).applyTo(currentProgram, monitor);
    }
    for(String[] p: t){
      Address ad = sp.getAddress(Long.parseUnsignedLong(p[0],16));
      if(getFunctionAt(ad)==null){ new CreateFunctionCmd(ad).applyTo(currentProgram, monitor); }
    }
    DecompInterface di = new DecompInterface(); di.openProgram(currentProgram);
    PrintWriter pw = new PrintWriter(new FileWriter(a[1]));
    for(String[] p: t){
      Address ad = sp.getAddress(Long.parseUnsignedLong(p[0],16));
      Function f = getFunctionAt(ad);
      pw.println("//==== "+p[1]+" @ "+p[0]+" body="+(f==null?"null":f.getBody().toString()));
      if(f==null){pw.println("// no function"); continue;}
      DecompileResults r = di.decompileFunction(f, 120, monitor);
      if(r.decompileCompleted()) pw.println(r.getDecompiledFunction().getC()); else pw.println("// FAIL "+r.getErrorMessage());
    }
    pw.close();
  }
}
