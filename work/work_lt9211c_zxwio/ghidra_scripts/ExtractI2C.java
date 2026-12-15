import ghidra.app.script.GhidraScript;
import ghidra.app.decompiler.*;
import ghidra.program.model.address.*;
import ghidra.program.model.listing.*;
import ghidra.program.model.pcode.*;
import ghidra.program.model.symbol.*;
import java.io.*;
import java.util.*;

public class ExtractI2C extends GhidraScript {
  Set<String> targets = new HashSet<>(Arrays.asList("HDMI_WriteI2C_Byte","HDMI_ReadI2C_Byte","WriteI2C_Byte","ReadI2C_Byte","icci_smbus_write_byte_data","icci_smbus_read_byte_data","msleep","Ocm_Timer0_Delay1ms","usleep_range","__const_udelay"));
  String expr(Varnode v, int depth) {
    if (v == null) return "?";
    if (v.isConstant()) return String.format("0x%x", v.getOffset());
    if (depth > 5) return "..";
    PcodeOp d = v.getDef();
    if (d == null) {
      HighVariable hv = v.getHigh();
      if (hv != null && hv.getName() != null) return hv.getName();
      if (v.isAddress()) { Symbol s = getSymbolAt(v.getAddress()); return s != null ? s.getName() : v.getAddress().toString(); }
      return v.toString();
    }
    String m = d.getMnemonic();
    switch (d.getOpcode()) {
      case PcodeOp.COPY: case PcodeOp.INT_ZEXT: case PcodeOp.INT_SEXT: case PcodeOp.SUBPIECE: case PcodeOp.CAST:
        return expr(d.getInput(0), depth+1);
      case PcodeOp.INT_AND: return "(" + expr(d.getInput(0),depth+1) + " & " + expr(d.getInput(1),depth+1) + ")";
      case PcodeOp.INT_OR: return "(" + expr(d.getInput(0),depth+1) + " | " + expr(d.getInput(1),depth+1) + ")";
      case PcodeOp.INT_XOR: return "(" + expr(d.getInput(0),depth+1) + " ^ " + expr(d.getInput(1),depth+1) + ")";
      case PcodeOp.INT_ADD: return "(" + expr(d.getInput(0),depth+1) + " + " + expr(d.getInput(1),depth+1) + ")";
      case PcodeOp.INT_SUB: return "(" + expr(d.getInput(0),depth+1) + " - " + expr(d.getInput(1),depth+1) + ")";
      case PcodeOp.INT_MULT: return "(" + expr(d.getInput(0),depth+1) + " * " + expr(d.getInput(1),depth+1) + ")";
      case PcodeOp.INT_DIV: case PcodeOp.INT_SDIV: return "(" + expr(d.getInput(0),depth+1) + " / " + expr(d.getInput(1),depth+1) + ")";
      case PcodeOp.INT_RIGHT: case PcodeOp.INT_SRIGHT: return "(" + expr(d.getInput(0),depth+1) + " >> " + expr(d.getInput(1),depth+1) + ")";
      case PcodeOp.INT_LEFT: return "(" + expr(d.getInput(0),depth+1) + " << " + expr(d.getInput(1),depth+1) + ")";
      case PcodeOp.INT_NEGATE: return "~" + expr(d.getInput(0),depth+1);
      case PcodeOp.CALL: {
        Address ta = d.getInput(0).getAddress(); Function f = getFunctionAt(ta);
        StringBuilder sb = new StringBuilder((f!=null?f.getName():ta.toString()) + "(");
        for (int i=1;i<d.getNumInputs();i++){ if(i>1) sb.append(","); sb.append(expr(d.getInput(i),depth+1)); }
        return sb.append(")@").append(d.getSeqnum().getTarget().toString()).toString();
      }
      case PcodeOp.LOAD: {
        return "*(" + expr(d.getInput(1),depth+1) + ")";
      }
      case PcodeOp.PTRSUB: case PcodeOp.PTRADD: return "(" + expr(d.getInput(0),depth+1) + "+" + expr(d.getInput(1),depth+1) + ")";
      case PcodeOp.MULTIEQUAL: {
        StringBuilder sb = new StringBuilder("phi(");
        for (int i=0;i<d.getNumInputs();i++){ if(i>0) sb.append("|"); sb.append(expr(d.getInput(i),depth+2)); }
        return sb.append(")").toString();
      }
      default:
        HighVariable hv = v.getHigh();
        return m + "(" + (hv!=null && hv.getName()!=null ? hv.getName() : "") + ")";
    }
  }
  String cond(PcodeBlockBasic bb) {
    if (bb == null) return "";
    StringBuilder sb = new StringBuilder();
    PcodeBlock cur = bb; int guard = 0;
    while (cur != null && guard++ < 3) {
      if (cur.getInSize() != 1) { if (guard==1) sb.append(cur.getInSize()==0?"entry":"merge"); break; }
      PcodeBlock p = cur.getIn(0);
      if (p instanceof PcodeBlockBasic) {
        PcodeBlockBasic pb = (PcodeBlockBasic)p;
        Iterator<PcodeOp> it = pb.getIterator(); PcodeOp last = null; while (it.hasNext()) last = it.next();
        if (last != null && last.getOpcode()==PcodeOp.CBRANCH) {
          boolean isTrue = pb.getTrueOut() == cur;
          sb.append((isTrue?"":"!(") + condExpr(last.getInput(1)) + (isTrue?"":")") + "@" + last.getSeqnum().getTarget() + "; ");
        } else if (last != null && last.getOpcode()==PcodeOp.BRANCHIND) {
          sb.append("switch@" + last.getSeqnum().getTarget() + "; ");
        }
      }
      cur = p;
    }
    return sb.toString();
  }
  String condExpr(Varnode v) {
    PcodeOp d = v.getDef();
    if (d == null) return expr(v,0);
    String op;
    switch (d.getOpcode()) {
      case PcodeOp.INT_EQUAL: op="=="; break; case PcodeOp.INT_NOTEQUAL: op="!="; break;
      case PcodeOp.INT_LESS: case PcodeOp.INT_SLESS: op="<"; break;
      case PcodeOp.INT_LESSEQUAL: case PcodeOp.INT_SLESSEQUAL: op="<="; break;
      case PcodeOp.BOOL_NEGATE: return "!" + condExpr(d.getInput(0));
      case PcodeOp.BOOL_AND: return "(" + condExpr(d.getInput(0)) + " && " + condExpr(d.getInput(1)) + ")";
      case PcodeOp.BOOL_OR: return "(" + condExpr(d.getInput(0)) + " || " + condExpr(d.getInput(1)) + ")";
      default: return expr(v,0);
    }
    return expr(d.getInput(0),1) + op + expr(d.getInput(1),1);
  }
  public void run() throws Exception {
    String[] a = getScriptArgs();
    BufferedReader br = new BufferedReader(new FileReader(a[0]));
    PrintWriter pw = new PrintWriter(new FileWriter(a[1]));
    pw.println("func\tfunc_addr\tcall_addr\tcallee\targs\tcondition");
    DecompInterface di = new DecompInterface(); di.openProgram(currentProgram);
    AddressFactory af = currentProgram.getAddressFactory();
    String l;
    while ((l = br.readLine()) != null) {
      String[] it = l.trim().split("\\s+"); if (it.length < 3 || !it[2].equals("D")) continue;
      Function f = getFunctionAt(af.getAddress(it[0])); if (f == null) continue;
      DecompileResults r = di.decompileFunction(f, 120, monitor);
      HighFunction hf = r.getHighFunction(); if (hf == null) { pw.println(f.getName()+"\t"+it[0]+"\t\tDECOMPILE_FAILED\t\t"); continue; }
      List<String[]> rows = new ArrayList<>();
      Iterator<PcodeOpAST> ops = hf.getPcodeOps();
      while (ops.hasNext()) {
        PcodeOpAST op = ops.next();
        if (op.getOpcode() != PcodeOp.CALL) continue;
        Function cf = getFunctionAt(op.getInput(0).getAddress());
        String cn = cf != null ? cf.getName() : op.getInput(0).getAddress().toString();
        boolean isT = targets.contains(cn);
        // also report calls to functions in the same driver (for call-order)
        StringBuilder sb = new StringBuilder();
        for (int i=1;i<op.getNumInputs();i++){ if(i>1) sb.append(", "); sb.append(expr(op.getInput(i),0)); }
        rows.add(new String[]{op.getSeqnum().getTarget().toString(), cn, isT? sb.toString() : "CALL:"+sb.toString(), cond(op.getParent())});
      }
      rows.sort((x,y)->x[0].compareTo(y[0]));
      for (String[] rr : rows) pw.println(f.getName()+"\t"+it[0]+"\t"+rr[0]+"\t"+rr[1]+"\t"+rr[2]+"\t"+rr[3]);
    }
    pw.close(); di.dispose();
  }
}
