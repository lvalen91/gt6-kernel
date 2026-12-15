package com.szchoiceway.canbus.jly.views;

import android.content.Context;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.canbus.jly.data.MainItemData;
import com.szchoiceway.eventcenter.EventUtils;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class MainModel implements IMainModel {
    private static final String TAG = "MainModel";
    private Context context;
    private ConcurrentHashMap<Integer, MainItemData> dataList = new ConcurrentHashMap<>();
    private ConcurrentHashMap<Integer, MainItemData> dataList1 = new ConcurrentHashMap<>();
    private ConcurrentHashMap<Integer, MainItemData> dataList2 = new ConcurrentHashMap<>();
    private IMainPresenter iMainPresenter;

    interface NewsDetailsID {
        public static final int EIGHT = 7;
        public static final int ELEVEN = 10;
        public static final int FIVE = 4;
        public static final int FOUR = 3;
        public static final int FOURTEEN = 13;
        public static final int NINE = 8;
        public static final int ONE = 0;
        public static final int SEVEN = 6;
        public static final int SIX = 5;
        public static final int TEN = 9;
        public static final int THIRTEEN = 12;
        public static final int THREE = 2;
        public static final int TWELVE = 11;
        public static final int TWO = 1;
    }

    public MainModel(IMainPresenter iMainPresenter) {
        this.iMainPresenter = iMainPresenter;
    }

    @Override // com.szchoiceway.canbus.jly.views.IMainModel
    public List<MainItemData> getInitData0(Context context) {
        this.context = context;
        this.dataList.put(0, new MainItemData(0, context.getString(R.string.lbl_jly_can_item_title43), 0, 0, "13:45", null, context.getString(R.string.lbl_jly_can_item_title56) + "14：50" + context.getString(R.string.lbl_jly_can_item_title57), 5));
        this.dataList.put(1, new MainItemData(1, context.getString(R.string.lbl_jly_can_item_title44), 0, 0, "03:45", null, "", 5));
        this.dataList.put(2, new MainItemData(2, context.getString(R.string.lbl_jly_can_item_title45), 0, 0, "2000\tkm", null, context.getString(R.string.lbl_jly_can_item_title56) + "14：50" + context.getString(R.string.lbl_jly_can_item_title57), 5));
        this.dataList.put(3, new MainItemData(3, context.getString(R.string.lbl_jly_can_item_title46), 0, 0, "5000\tkm", null, "", 5));
        this.dataList.put(4, new MainItemData(4, context.getString(R.string.lbl_jly_can_item_title47), 0, 0, "23.90\tl/100 km", null, context.getString(R.string.lbl_jly_can_item_title56) + "14：50" + context.getString(R.string.lbl_jly_can_item_title57), 5));
        this.dataList.put(5, new MainItemData(5, context.getString(R.string.lbl_jly_can_item_title48), 0, 0, "123.90\tl/100 km", null, "", 5));
        this.dataList.put(6, new MainItemData(6, context.getString(R.string.lbl_jly_can_item_title49), 0, 0, "-26.5\t℃", null, "", 5));
        this.dataList.put(7, new MainItemData(7, context.getString(R.string.lbl_jly_can_item_title50), 0, 0, "130\tkm/h", null, "", 5));
        this.dataList.put(8, new MainItemData(8, context.getString(R.string.lbl_jly_can_item_title51), 0, 0, "230\tkm/h", null, "", 5));
        this.dataList.put(9, new MainItemData(9, context.getString(R.string.lbl_jly_can_item_title52), 0, 0, "-38\t°", null, "", 5));
        this.dataList.put(10, new MainItemData(10, context.getString(R.string.lbl_jly_can_item_title53), 0, 0, "120\tkm", null, "", 5));
        this.dataList.put(11, new MainItemData(11, context.getString(R.string.lbl_jly_can_item_title54), 0, 0, "120\tkm/h", null, context.getString(R.string.lbl_jly_can_item_title56) + "14：50" + context.getString(R.string.lbl_jly_can_item_title57), 5));
        this.dataList.put(12, new MainItemData(12, context.getString(R.string.lbl_jly_can_item_title55), 0, 0, "220\tkm/h", null, "", 5));
        return new ArrayList(this.dataList.values());
    }

    @Override // com.szchoiceway.canbus.jly.views.IMainModel
    public List<MainItemData> getInitData1(Context context) {
        if (this.context == null) {
            this.context = context;
        }
        this.dataList1.put(0, new MainItemData(0, new byte[]{0, 2, 0, 0}, context.getString(R.string.lbl_jly_can_item_title0), 0, 2, context.getString(R.string.lbl_jly_can_item_title1), new String[]{context.getString(R.string.lbl_jly_can_item_title2), context.getString(R.string.lbl_jly_can_item_title1), context.getString(R.string.lbl_jly_can_item_title3)}, context.getString(R.string.lbl_jly_can_item_title4), 4));
        this.dataList1.put(1, new MainItemData(1, new byte[]{0, 2, 1, 0}, context.getString(R.string.lbl_jly_can_item_title5), 0, 1, context.getString(R.string.lbl_jly_can_item_title6), new String[]{context.getString(R.string.lbl_jly_can_item_title6), context.getString(R.string.lbl_jly_can_item_title7)}, context.getString(R.string.lbl_jly_can_item_title8), 4));
        this.dataList1.put(2, new MainItemData(2, new byte[]{0, 2, 2, 0}, context.getString(R.string.lbl_jly_can_item_title9), 0, 1, context.getString(R.string.lbl_jly_can_item_title6), new String[]{context.getString(R.string.lbl_jly_can_item_title6), context.getString(R.string.lbl_jly_can_item_title7)}, context.getString(R.string.lbl_jly_can_item_title10), 4));
        this.dataList1.put(3, new MainItemData(3, new byte[]{0, 2, 3, 0}, context.getString(R.string.lbl_jly_can_item_title11), 0, 1, context.getString(R.string.lbl_jly_can_item_title12), new String[]{context.getString(R.string.lbl_jly_can_item_title14), context.getString(R.string.lbl_jly_can_item_title13)}, context.getString(R.string.lbl_jly_can_item_title15), 4));
        this.dataList1.put(4, new MainItemData(4, new byte[]{0, 2, 4, 0}, context.getString(R.string.lbl_jly_can_item_title16), 0, 2, context.getString(R.string.lbl_jly_can_item_title17), new String[]{context.getString(R.string.lbl_jly_can_item_title18), context.getString(R.string.lbl_jly_can_item_title19), context.getString(R.string.lbl_jly_can_item_title20)}, context.getString(R.string.lbl_jly_can_item_title21), 4));
        this.dataList1.put(7, new MainItemData(5, new byte[]{0, 2, 7, 0}, context.getString(R.string.lbl_jly_can_item_title22), 0, 1, context.getString(R.string.lbl_jly_can_item_title23), new String[]{context.getString(R.string.lbl_jly_can_item_title25), context.getString(R.string.lbl_jly_can_item_title24)}, context.getString(R.string.lbl_jly_can_item_title26), 4));
        this.dataList1.put(9, new MainItemData(6, new byte[]{0, 2, 9, 0}, context.getString(R.string.lbl_jly_can_item_title27), 0, 0, context.getString(R.string.lbl_jly_can_item_title28), new String[]{context.getString(R.string.lbl_jly_can_item_title29), context.getString(R.string.lbl_jly_can_item_title30)}, context.getString(R.string.lbl_jly_can_item_title31), 4));
        this.dataList1.put(10, new MainItemData(7, new byte[]{0, 2, 10, 0}, context.getString(R.string.lbl_jly_can_item_title32), 0, 0, context.getString(R.string.lbl_jly_can_item_title33), new String[]{context.getString(R.string.lbl_jly_can_item_title33), context.getString(R.string.lbl_jly_can_item_title35)}, context.getString(R.string.lbl_jly_can_item_title36), 4));
        this.dataList1.put(11, new MainItemData(8, new byte[]{-10, 2, 1, 0}, context.getString(R.string.lbl_jly_can_item_title58), 0, 0, context.getString(R.string.lbl_jly_can_item_title33), new String[]{context.getString(R.string.lbl_jly_can_item_title33), context.getString(R.string.lbl_jly_can_item_title35)}, context.getString(R.string.lbl_jly_can_item_title60), 4));
        this.dataList1.put(12, new MainItemData(9, new byte[]{-10, 2, 2, 0}, context.getString(R.string.lbl_jly_can_item_title59), 0, 0, context.getString(R.string.lbl_jly_can_item_title33), new String[]{context.getString(R.string.lbl_jly_can_item_title33), context.getString(R.string.lbl_jly_can_item_title35)}, context.getString(R.string.lbl_jly_can_item_title61), 4));
        return new ArrayList(this.dataList1.values());
    }

    @Override // com.szchoiceway.canbus.jly.views.IMainModel
    public List<MainItemData> getInitData2(Context context) {
        if (this.context == null) {
            this.context = context;
        }
        this.dataList2.put(5, new MainItemData(0, new byte[]{0, 2, 5, 0}, context.getString(R.string.lbl_jly_can_item_title37), 0, 30, "10\ts", new String[]{"0s", "10s", "20s", "30s", "40s", "50s", "60s", "70s", "80s", "90s", "100s", "110s", "120s", "130s", "140s", "150s", "160s", "170s", "180s", "190s", "200s", "210s", "220s", "230s", "240s", "250s", "260s", "270s", "280s", "290s", "300s"}, context.getString(R.string.lbl_jly_can_item_title38), 2));
        this.dataList2.put(8, new MainItemData(1, new byte[]{0, 2, 8, 0}, context.getString(R.string.lbl_jly_can_item_title39), 0, 12, "10\ts", new String[]{"0s", "10s", "20s", "30s", "40s", "50s", "60s", "70s", "80s", "90s", "100s", "110s", "120s"}, context.getString(R.string.lbl_jly_can_item_title40), 2));
        this.dataList2.put(6, new MainItemData(2, new byte[]{0, 2, 6, 0}, context.getString(R.string.lbl_jly_can_item_title41), 0, 100, "100\t%", null, context.getString(R.string.lbl_jly_can_item_title42), 2));
        return new ArrayList(this.dataList2.values());
    }

    @Override // com.szchoiceway.canbus.jly.views.IMainModel
    public List<MainItemData> getResfresh(byte[] bytes) throws RemoteException {
        String str;
        switch (bytes[3] & 255) {
            case 0:
                boolean z = (bytes[4] & 128) > 0;
                int i = bytes[4] & 127;
                int i2 = bytes[5] & 255;
                Date date = new Date();
                date.setHours(i);
                date.setMinutes(i2);
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("hh:mm");
                SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("HH:mm");
                if (z) {
                    str = simpleDateFormat.format(date);
                } else {
                    str = simpleDateFormat2.format(date);
                }
                String str2 = this.context.getString(R.string.lbl_jly_can_item_title56) + str + this.context.getString(R.string.lbl_jly_can_item_title57);
                MainItemData mainItemData = this.dataList.get(0);
                MainItemData mainItemData2 = this.dataList.get(2);
                MainItemData mainItemData3 = this.dataList.get(4);
                MainItemData mainItemData4 = this.dataList.get(11);
                mainItemData.strDes = str2;
                mainItemData2.strDes = str2;
                mainItemData3.strDes = str2;
                mainItemData4.strDes = str2;
                break;
            case 1:
                this.dataList.get(0).strValue = (((bytes[4] & 255) * 256) + (bytes[5] & 255)) + ":" + (bytes[6] & 255) + "\th";
                break;
            case 2:
                this.dataList.get(1).strValue = (((bytes[4] & 255) * 256) + (bytes[5] & 255)) + ":" + (bytes[6] & 255) + "\th";
                break;
            case 3:
                this.dataList.get(2).strValue = getStrValue(((bytes[4] & 255) * 256) + (bytes[5] & 255));
                break;
            case 4:
                this.dataList.get(3).strValue = getStrValue(((bytes[4] & 255) * 256) + (bytes[5] & 255));
                break;
            case 5:
                int i3 = ((bytes[4] & 255) * 256) + (bytes[5] & 255);
                String tWoPoint = formatTWoPoint(((double) i3) * 0.01d);
                MainItemData mainItemData5 = this.dataList.get(4);
                if (i3 > 4094) {
                    mainItemData5.strValue = "--";
                } else {
                    mainItemData5.strValue = getStrValue1(tWoPoint);
                }
                break;
            case 6:
                int i4 = ((bytes[4] & 255) * 256) + (bytes[5] & 255);
                String tWoPoint2 = formatTWoPoint(((double) i4) * 0.01d);
                MainItemData mainItemData6 = this.dataList.get(5);
                if (i4 > 4094) {
                    mainItemData6.strValue = "--";
                } else {
                    mainItemData6.strValue = getStrValue1(tWoPoint2);
                }
                break;
            case 7:
                int i5 = bytes[4] & 255;
                double d = ((double) (((bytes[5] & 255) * 256) + (bytes[6] & 255))) * 0.1d;
                if (i5 > 1) {
                    d = -d;
                }
                String onePoint = formatOnePoint(d);
                MainItemData mainItemData7 = this.dataList.get(6);
                String temp = null;
                try {
                    if (this.iMainPresenter.getCanService() != null) {
                        temp = this.iMainPresenter.getCanService().formatTemp(onePoint);
                    }
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
                if (TextUtils.isEmpty(temp)) {
                    temp = "";
                }
                mainItemData7.strValue = temp;
                break;
            case 8:
                int i6 = ((bytes[4] & 255) * 256) + (bytes[5] & 255);
                MainItemData mainItemData8 = this.dataList.get(7);
                if (i6 > 510) {
                    mainItemData8.strValue = "--";
                } else {
                    mainItemData8.strValue = getStrValue2(i6);
                }
                break;
            case 9:
                int i7 = ((bytes[4] & 255) * 256) + (bytes[5] & 255);
                MainItemData mainItemData9 = this.dataList.get(8);
                if (i7 > 510) {
                    mainItemData9.strValue = "--";
                } else {
                    mainItemData9.strValue = getStrValue2(i7);
                }
                break;
            case 10:
                int i8 = bytes[4] & 255;
                int i9 = ((bytes[5] & 255) * 256) + (bytes[6] & 255);
                if (i8 > 0) {
                    i9 = -i9;
                }
                this.dataList.get(9).strValue = i9 + "\t°";
                break;
            case 11:
                int i10 = ((bytes[4] & 255) * 256) + (bytes[5] & 255);
                MainItemData mainItemData10 = this.dataList.get(10);
                if (i10 > 4094) {
                    mainItemData10.strValue = "--\t";
                } else {
                    mainItemData10.strValue = getStrValue(i10);
                }
                break;
            case 12:
                int i11 = ((bytes[4] & 255) * 256) + (bytes[5] & 255);
                MainItemData mainItemData11 = this.dataList.get(11);
                if (i11 > 510) {
                    mainItemData11.strValue = "--\t";
                } else {
                    mainItemData11.strValue = getStrValue2(i11);
                }
                break;
            case 13:
                int i12 = ((bytes[4] & 255) * 256) + (bytes[5] & 255);
                MainItemData mainItemData12 = this.dataList.get(12);
                if (i12 > 510) {
                    mainItemData12.strValue = "--\t";
                } else {
                    mainItemData12.strValue = getStrValue2(i12);
                }
                break;
        }
        ArrayList arrayList = new ArrayList(this.dataList.values());
        Collections.sort(arrayList, new Comparator<MainItemData>() { // from class: com.szchoiceway.canbus.jly.views.MainModel.1
            @Override // java.util.Comparator
            public int compare(MainItemData o1, MainItemData o2) {
                return o1.id - o2.id;
            }
        });
        return arrayList;
    }

    private String getStrValue2(int result) {
        try {
            if (new SysProviderOpt(this.context).getRecordBoolean(SysProviderOpt.CAN_SET_MILES_SWITCH_KEY, false)) {
                return new DecimalFormat("#.###").format(((double) result) * 0.6213712d) + "\tmph";
            }
            return result + "\tkm/h";
        } catch (NumberFormatException e) {
            e.printStackTrace();
            return result + "\tkm/h";
        }
    }

    private String getStrValue1(String strResult) {
        try {
            Double dValueOf = Double.valueOf(strResult);
            if (new SysProviderOpt(this.context).getRecordBoolean(SysProviderOpt.CAN_SET_MILES_SWITCH_KEY, false)) {
                return new DecimalFormat("#.#####").format(dValueOf.doubleValue() * 0.00425d) + "\tmpg";
            }
            return strResult + "\tl/100km";
        } catch (NumberFormatException e) {
            e.printStackTrace();
            return strResult + "\tl/100km";
        }
    }

    private String getStrValue(int mileage) {
        try {
            if (this.context == null) {
                return mileage + "\tkm";
            }
            if (new SysProviderOpt(this.context).getRecordBoolean(SysProviderOpt.CAN_SET_MILES_SWITCH_KEY, false)) {
                return new DecimalFormat("#.##").format(((double) mileage) * 0.621371192237d) + "\tmi";
            }
            return mileage + "\tkm";
        } catch (Exception e) {
            e.printStackTrace();
            return mileage + "\tkm";
        }
    }

    public static String formatTWoPoint(double value) {
        return new DecimalFormat("###.00").format(value);
    }

    public static String formatOnePoint(double value) {
        return new DecimalFormat("###.0").format(value);
    }

    @Override // com.szchoiceway.canbus.jly.views.IMainModel
    public List<MainItemData> getResfresh1(byte[] bytes) {
        if (bytes.length < 4) {
            return null;
        }
        for (int i = 0; i < bytes.length; i++) {
            if (i != 11 && i != 12 && this.dataList1.containsKey(Integer.valueOf(i))) {
                MainItemData mainItemData = this.dataList1.get(Integer.valueOf(i));
                int i2 = i + 3;
                if (i2 < bytes.length) {
                    mainItemData.value = bytes[i2] & 255;
                }
            }
        }
        ArrayList arrayList = new ArrayList(this.dataList1.values());
        Collections.sort(arrayList, new Comparator<MainItemData>() { // from class: com.szchoiceway.canbus.jly.views.MainModel.2
            @Override // java.util.Comparator
            public int compare(MainItemData o1, MainItemData o2) {
                return o1.id - o2.id;
            }
        });
        return arrayList;
    }

    @Override // com.szchoiceway.canbus.jly.views.IMainModel
    public List<MainItemData> getResfresh2(byte[] bytes) {
        if (bytes.length < 4) {
            return null;
        }
        Log.e(TAG, "===getResfresh2===" + EventUtils.bytesToHexString(bytes));
        for (int i = 0; i < bytes.length; i++) {
            if (this.dataList2.containsKey(Integer.valueOf(i))) {
                MainItemData mainItemData = this.dataList2.get(Integer.valueOf(i));
                int i2 = i + 3;
                if (i2 < bytes.length) {
                    mainItemData.value = bytes[i2] & 255;
                }
            }
        }
        ArrayList arrayList = new ArrayList(this.dataList2.values());
        Collections.sort(arrayList, new Comparator<MainItemData>() { // from class: com.szchoiceway.canbus.jly.views.MainModel.3
            @Override // java.util.Comparator
            public int compare(MainItemData o1, MainItemData o2) {
                return o1.id - o2.id;
            }
        });
        return arrayList;
    }

    @Override // com.szchoiceway.canbus.jly.views.IMainModel
    public List<MainItemData> getResfreshExtra(byte[] bytes) {
        if (bytes.length < 4) {
            return null;
        }
        int i = bytes[3] & 255;
        if (i == 1) {
            this.dataList1.get(11).value = bytes[4] & 255;
        } else if (i == 2) {
            this.dataList1.get(12).value = bytes[4] & 255;
        }
        ArrayList arrayList = new ArrayList(this.dataList1.values());
        Collections.sort(arrayList, new Comparator<MainItemData>() { // from class: com.szchoiceway.canbus.jly.views.MainModel.4
            @Override // java.util.Comparator
            public int compare(MainItemData o1, MainItemData o2) {
                return o1.id - o2.id;
            }
        });
        return arrayList;
    }
}
