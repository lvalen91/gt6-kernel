import ghidra.app.script.GhidraScript;
import ghidra.app.decompiler.*;
import ghidra.program.model.address.*;
import ghidra.program.model.listing.*;
import ghidra.app.cmd.disassemble.DisassembleCommand;
import ghidra.app.cmd.function.CreateFunctionCmd;
import java.io.*;
public class Decomp extends GhidraScript {
  public void run() throws Exception {
    String[] a = getScriptArgs();
    String out = a[0];
    PrintWriter pw = new PrintWriter(new FileWriter(out));
    DecompInterface di = new DecompInterface();
    di.openProgram(currentProgram);
    for (int i = 1; i < a.length; i++) {
      String[] p = a[i].split(":");
      Address s = toAddr(Long.parseUnsignedLong(p[0], 16));
      Address e = toAddr(Long.parseUnsignedLong(p[1], 16) - 1);
      AddressSet set = new AddressSet(s, e);
      DisassembleCommand dc = new DisassembleCommand(set, set, true);
      dc.applyTo(currentProgram, monitor);
      Function f = getFunctionAt(s);
      if (f == null) {
        CreateFunctionCmd cf = new CreateFunctionCmd(null, s, set, ghidra.program.model.symbol.SourceType.USER_DEFINED);
        cf.applyTo(currentProgram, monitor);
        f = getFunctionAt(s);
      }
      if (f == null) { pw.println("// no function at " + s); continue; }
      DecompileResults r = di.decompileFunction(f, 300, monitor);
      pw.println("// ===== " + f.getName() + " @ " + s);
      pw.println(r.getDecompiledFunction() == null ? r.getErrorMessage() : r.getDecompiledFunction().getC());
    }
    pw.close();
  }
}
