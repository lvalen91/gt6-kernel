import ghidra.app.script.GhidraScript;
import ghidra.app.decompiler.*;
import ghidra.program.model.listing.*;
import ghidra.program.model.address.*;
import ghidra.program.model.symbol.*;
import java.io.*;
import java.nio.file.*;
public class DecompAll extends GhidraScript {
  public void run() throws Exception {
    String[] a = getScriptArgs();
    String syms = a[0]; String out = a[1];
    Address base = currentProgram.getImageBase();
    boolean arm32 = currentProgram.getLanguage().getLanguageDescription().getSize()==32;
    if (new File(syms).exists()) {
      for (String line : Files.readAllLines(Paths.get(syms))) {
        String[] p = line.trim().split("\\s+");
        if (p.length<3 || p[0].length()<4) continue;
        if (!(p[1].equals("T")||p[1].equals("t"))) continue;
        long off = Long.parseUnsignedLong(p[0],16) & ~1L;
        Address ad = base.add(off);
        try {
          Function f = getFunctionAt(ad);
          if (f==null) { disassemble(ad); f = createFunction(ad, p[2]); }
          if (f!=null) f.setName(p[2], SourceType.USER_DEFINED);
          else createLabel(ad, p[2], true);
        } catch (Exception e) { println("sym fail "+p[2]+" "+e); }
      }
      analyzeAll(currentProgram);
    }
    DecompInterface di = new DecompInterface();
    di.openProgram(currentProgram);
    PrintWriter pw = new PrintWriter(new FileWriter(out));
    for (Function f : currentProgram.getFunctionManager().getFunctions(true)) {
      if (f.isExternal() || f.isThunk()) continue;
      DecompileResults r = di.decompileFunction(f, 120, monitor);
      pw.println("// ==== FUNC " + f.getName() + " @ " + f.getEntryPoint() + " (fileoff-ish base " + base + ")");
      if (r!=null && r.decompileCompleted()) pw.println(r.getDecompiledFunction().getC());
      else pw.println("// decompile failed");
    }
    pw.close();
  }
}
