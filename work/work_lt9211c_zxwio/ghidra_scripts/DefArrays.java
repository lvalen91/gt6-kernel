import ghidra.app.script.GhidraScript;
import ghidra.program.model.data.*;
import ghidra.program.model.address.*;
import java.io.*;
public class DefArrays extends GhidraScript {
  public void run() throws Exception {
    BufferedReader br = new BufferedReader(new FileReader(getScriptArgs()[0]));
    String l;
    while ((l = br.readLine()) != null) {
      String[] p = l.trim().split("\\s+"); if (p.length < 2) continue;
      Address a = toAddr(p[0]); int n = Integer.parseInt(p[1]);
      try {
        clearListing(a, a.add(n-1));
        createData(a, new ArrayDataType(ByteDataType.dataType, n, 1));
      } catch (Exception e) { println("FAIL " + p[0] + " " + e); }
    }
  }
}
