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
    List<String> lines = java.nio.file.Files.readAllLines(new File(a[0]).toPath());
    PrintWriter out = new PrintWriter(new FileWriter(a[1]));
    for (String nr : new String[]{"__stack_chk_fail","panic","__warn_printk","do_exit","BUG"}) {
      for (ghidra.program.model.symbol.Symbol sy : currentProgram.getSymbolTable().getGlobalSymbols(nr)) {
        Address ad = sy.getAddress();
        new DisassembleCommand(ad,null,true).applyTo(currentProgram, monitor);
        if (getFunctionAt(ad)==null) new CreateFunctionCmd(ad).applyTo(currentProgram,monitor);
        Function f=getFunctionAt(ad); if(f!=null) f.setNoReturn(true);
        println("noreturn "+nr+" "+ad);
      }
    }
    List<Address> addrs = new ArrayList<>();
    for (String l : lines) { l=l.trim(); if(l.isEmpty())continue; String[] p=l.split("\\s+");
      Address ad = toAddr(Long.parseUnsignedLong(p[0],16));
      new DisassembleCommand(ad,null,true).applyTo(currentProgram, monitor);
      addrs.add(ad);}
    for (Address ad: addrs){ if(getFunctionAt(ad)==null){ new CreateFunctionCmd(ad).applyTo(currentProgram,monitor);} }
    DecompInterface d = new DecompInterface(); d.openProgram(currentProgram);
    for (Address ad: addrs){ Function f=getFunctionAt(ad);
      out.println("/////// "+ad+" "+(f==null?"NOFUNC":f.getName()+" body="+f.getBody().getMinAddress()+"-"+f.getBody().getMaxAddress()));
      if(f==null) continue;
      DecompileResults r=d.decompileFunction(f,120,monitor);
      if(r.decompileCompleted()) out.println(r.getDecompiledFunction().getC()); else out.println("FAIL "+r.getErrorMessage());
    }
    out.close();
  }
}
