import ghidra.app.script.GhidraScript;
import ghidra.app.util.cparser.C.CParserUtils;
import ghidra.app.cmd.function.ApplyFunctionSignatureCmd;
import ghidra.program.model.data.*;
import ghidra.program.model.listing.*;
import ghidra.program.model.symbol.*;
import java.io.*;
public class ApplySigs extends GhidraScript {
  public void run() throws Exception {
    BufferedReader br = new BufferedReader(new FileReader(getScriptArgs()[0]));
    String l;
    while ((l = br.readLine()) != null) {
      l = l.trim(); if (l.isEmpty()) continue;
      String[] p = l.split("\\|", 2);
      Function f = getFunctionAt(toAddr(p[0].trim()));
      if (f == null) { println("NOFUNC " + p[0]); continue; }
      FunctionDefinitionDataType sig = CParserUtils.parseSignature((ghidra.app.services.DataTypeManagerService)null, currentProgram, p[1].trim(), true);
      if (sig == null) { println("PARSEFAIL " + l); continue; }
      ApplyFunctionSignatureCmd cmd = new ApplyFunctionSignatureCmd(f.getEntryPoint(), sig, SourceType.USER_DEFINED);
      if (!cmd.applyTo(currentProgram, monitor)) println("APPLYFAIL " + l + " " + cmd.getStatusMsg());
    }
  }
}
