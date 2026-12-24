// Decompile functions that reference camera config strings, and their callers.
import ghidra.app.script.GhidraScript;
import ghidra.app.decompiler.*;
import ghidra.program.model.address.*;
import ghidra.program.model.listing.*;
import ghidra.program.model.symbol.*;
import java.util.*;
import java.io.*;

public class DumpCamRows extends GhidraScript {
    public void run() throws Exception {
        String[] keys = {"Camera.Row%d", "VH: VideoSourceDRVC created", "VH: VideoSource FFC created",
                         "VH: VideoSourceDSVC created", "VH: VideoSourceARVC created", "VH: Rear view camera is not configured",
                         "VH: ERR: Scaling touch coordinates %d", "VH: Success sending touch info", "VH: Switch View Request = %d"};
        PrintWriter out = new PrintWriter(new FileWriter(getScriptArgs()[0]));
        DecompInterface di = new DecompInterface(); di.openProgram(currentProgram);
        Set<Function> done = new HashSet<>();
        Listing lst = currentProgram.getListing();
        for (String k : keys) {
            Address a = find(null, k.getBytes("ASCII"));
            if (a == null) { out.println("NOSTR " + k); continue; }
            out.println("=== STRING " + k + " @ " + a);
            for (Reference r : getReferencesTo(a)) {
                Function f = getFunctionContaining(r.getFromAddress());
                if (f == null) { out.println("ref from " + r.getFromAddress() + " (no func)"); continue; }
                dump(di, f, out, done);
                if (k.startsWith("Camera.Row")) {
                    // callers of the reader and of its callers
                    for (Function c : f.getCallingFunctions(monitor)) {
                        dump(di, c, out, done);
                        for (Function c2 : c.getCallingFunctions(monitor)) dump(di, c2, out, done);
                    }
                }
            }
        }
        out.close();
    }
    void dump(DecompInterface di, Function f, PrintWriter out, Set<Function> done) {
        if (!done.add(f)) return;
        DecompileResults res = di.decompileFunction(f, 120, monitor);
        out.println("----- FUNC " + f.getName() + " @ " + f.getEntryPoint());
        if (res != null && res.getDecompiledFunction() != null) out.println(res.getDecompiledFunction().getC());
    }
}
