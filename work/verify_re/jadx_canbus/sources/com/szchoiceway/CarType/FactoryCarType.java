package com.szchoiceway.CarType;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.view.GravityCompat;
import com.szchoiceway.canbus.Maserati.AtmosphereMainActivity;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.eventcenter.EventUtils;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlSerializer;

/* JADX INFO: loaded from: classes.dex */
public class FactoryCarType extends FragmentBase implements View.OnClickListener {
    private static final int REQUEST_CODE_AIR_SUPPLIERID = 0;
    private static final String TAG = "FactoryCarType";
    private static String usb_dir = "/storage/usb_storage/";
    private CarBrandAdapter mCarBrandAdp;
    private CarFactoryUtils mCarFactory;
    private CarTypeAdapter mCarTypeAdp;
    private CarYearAdapter mCarYearAdp;
    private CarFactoryUtils.LogoInfo mLogoInfo;
    private String[] mProtocolList;
    private Spinner mProtocolSpnnier;
    private int mUINumber = 0;
    private int mLogoType = 0;
    private SysProviderOpt mSysProvider = null;
    private int mCarSelected = 0;
    private int mBrandSelected = 0;
    private int[] mCarTypeIDNum = null;
    private CarFactoryUtils.CarGroupInfo[] mCarGroupInfo = null;
    private ListView mLvCarTypeLst = null;
    private ListView mLvCarBrand = null;
    private ListView mLvCarYearLst = null;
    private TextView mCarTypeInfor = null;
    private boolean bEnableCustomize = false;
    private int mAirSupplierID = 0;
    private TextView mTvProtocol = null;
    private CarFactoryUtils.CarYearInfo[] mCarYearInfo = null;
    private int mCarYearSelected = 0;
    private int iLogoSelected = 0;
    private int mCarYear = 0;
    private AdapterView.OnItemSelectedListener mProtocolItemSelectedListener = new AdapterView.OnItemSelectedListener() { // from class: com.szchoiceway.CarType.FactoryCarType.1
        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> parent) {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
            Log.i(FactoryCarType.TAG, "onItemSelected = " + position);
            FactoryCarType.this.setSelectedCarAirInfo(position);
        }
    };
    protected Toast mTip = null;
    private int iClickCount = 0;
    private Handler mHandler = new Handler() { // from class: com.szchoiceway.CarType.FactoryCarType.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 1000) {
                return;
            }
            FactoryCarType.this.iClickCount = 0;
        }
    };

    public FactoryCarType() {
        this.mCarTypeAdp = new CarTypeAdapter();
        this.mCarBrandAdp = new CarBrandAdapter();
        this.mCarYearAdp = new CarYearAdapter();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View viewInflate;
        SysProviderOpt provider = this.mApp.getProvider();
        this.mSysProvider = provider;
        int recordInteger = provider.getRecordInteger("Sys_UINumber", this.mUINumber);
        this.mUINumber = recordInteger;
        if (recordInteger == 44) {
            viewInflate = inflater.inflate(R.layout.factory_car_type_1920x720, (ViewGroup) null);
        } else {
            viewInflate = inflater.inflate(R.layout.factory_car_type, (ViewGroup) null);
        }
        this.mLogoType = this.mSysProvider.getRecordInteger("Sys_LogoType", 0);
        this.mCarYear = this.mSysProvider.getRecordInteger("Sys_CarInfor_ID", 0);
        this.mCarFactory = new CarFactoryUtils(getActivity());
        initView(viewInflate);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.mHandler.removeCallbacks(null);
        this.mHandler.removeCallbacksAndMessages(null);
    }

    private void initView(View v) {
        TextView textView = (TextView) v.findViewById(R.id.TvCarTypeInfor);
        this.mCarTypeInfor = textView;
        if (textView != null) {
            textView.setOnClickListener(this);
        }
        this.mLvCarBrand = (ListView) v.findViewById(R.id.listCarBrand);
        this.mLvCarTypeLst = (ListView) v.findViewById(R.id.listCarType);
        this.mLvCarYearLst = (ListView) v.findViewById(R.id.listCarYear);
        ListView listView = this.mLvCarBrand;
        if (listView != null) {
            listView.setAdapter((ListAdapter) this.mCarBrandAdp);
            this.mLvCarBrand.setOnItemClickListener(this.mCarBrandAdp);
        }
        ListView listView2 = this.mLvCarTypeLst;
        if (listView2 != null) {
            listView2.setAdapter((ListAdapter) this.mCarTypeAdp);
            this.mLvCarTypeLst.setOnItemClickListener(this.mCarTypeAdp);
        }
        ListView listView3 = this.mLvCarYearLst;
        if (listView3 != null) {
            listView3.setAdapter((ListAdapter) this.mCarYearAdp);
            this.mLvCarYearLst.setOnItemClickListener(this.mCarYearAdp);
        }
        loadCarTypeInfo();
        Button button = (Button) v.findViewById(R.id.btnImportCarType);
        if (button != null) {
            button.setOnClickListener(this);
        }
        Button button2 = (Button) v.findViewById(R.id.btnReSetCarType);
        if (button2 != null) {
            button2.setOnClickListener(this);
        }
        Button button3 = (Button) v.findViewById(R.id.btnSaveCarType);
        if (button3 != null) {
            button3.setVisibility(this.bEnableCustomize ? 0 : 8);
            button3.setOnClickListener(this);
        }
        Button button4 = (Button) v.findViewById(R.id.btnProtocol);
        if (button4 != null) {
            button4.setOnClickListener(this);
        }
        if (this.mProtocolList == null) {
            this.mProtocolList = getResources().getStringArray(R.array.AirProtocol);
        }
        this.mTvProtocol = (TextView) v.findViewById(R.id.TvProtocol);
        Spinner spinner = (Spinner) v.findViewById(R.id.chooseAirSupply);
        this.mProtocolSpnnier = spinner;
        initSpnnier(spinner, this.mProtocolList, this.mProtocolItemSelectedListener);
        this.mAirSupplierID = this.mSysProvider.getRecordInteger("Sys_camry_air_Supplier_id", 0);
        Log.i(TAG, "mAirSupplierID = " + this.mAirSupplierID + ", mProtocolSpnnier = " + this.mProtocolSpnnier.getCount());
        if (this.mAirSupplierID < this.mProtocolSpnnier.getCount()) {
            this.mProtocolSpnnier.setSelection(this.mAirSupplierID);
        }
        TextView textView2 = this.mTvProtocol;
        if (textView2 != null) {
            String[] strArr = this.mProtocolList;
            int length = strArr.length;
            int i = this.mAirSupplierID;
            if (length > i) {
                textView2.setText(strArr[i]);
            }
        }
    }

    private void initSpnnier(Spinner spinner, String[] array, AdapterView.OnItemSelectedListener listener) {
        ArrayList arrayList = new ArrayList(array.length);
        for (String str : array) {
            arrayList.add(str);
        }
        ArrayAdapter arrayAdapter = new ArrayAdapter(getActivity(), android.R.layout.simple_spinner_item, arrayList);
        arrayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter((SpinnerAdapter) arrayAdapter);
        spinner.setOnItemSelectedListener(listener);
    }

    private void loadCarTypeInfo() {
        this.mBrandSelected = 0;
        this.mCarSelected = 0;
        this.mCarFactory.loadCarType();
        this.mCarTypeIDNum = this.mCarFactory.getCarTypeIDNum();
        this.mCarGroupInfo = this.mCarFactory.getCarGroupInfo();
        this.mCarBrandAdp.notifyDataSetChanged();
        this.mCarTypeAdp.notifyDataSetChanged();
        int length = getResources().getStringArray(R.array.carType).length;
        if (this.mCarTypeInfor == null || this.mCarGroupInfo == null || this.mSysProvider == null) {
            return;
        }
        for (int i = 0; i < this.mCarGroupInfo.length; i++) {
            for (int i2 = 0; i2 < this.mCarGroupInfo[i].getCarGroupId().length && i2 < length; i2++) {
                if (this.mLogoType == this.mCarGroupInfo[i].getCarGroupId()[i2]) {
                    this.mCarSelected = i2;
                    this.mBrandSelected = i;
                    this.mLvCarTypeLst.setSelection(i2);
                    this.mLvCarBrand.setSelection(i);
                    this.mLvCarTypeLst.smoothScrollToPosition(i2);
                    this.mLvCarBrand.smoothScrollToPosition(i);
                    this.mCarTypeInfor.setText(getResources().getStringArray(R.array.carType)[this.mLogoType]);
                    CarFactoryUtils.LogoInfo carLogoInfo = this.mCarFactory.getCarLogoInfo(this.mLogoType, this.mCustomerType);
                    this.mLogoInfo = carLogoInfo;
                    if (this.mLvCarYearLst != null && carLogoInfo != null && carLogoInfo.getCarInfo() != null && this.mLogoInfo.getCarInfo().length > 0) {
                        Log.i(TAG, "loadCarTypeInfo mCarYear = " + this.mCarYear);
                        this.mCarYearInfo = this.mCarFactory.getCarYearInfo();
                        int i3 = this.mCarYear;
                        this.mCarYearSelected = i3;
                        this.mLvCarYearLst.setSelection(i3);
                        this.mCarYearAdp.notifyDataSetChanged();
                    }
                }
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        CarFactoryUtils.CarGroupInfo[] carGroupInfoArr;
        switch (view.getId()) {
            case R.id.TvCarTypeInfor /* -1609955732 */:
                int i = this.iClickCount + 1;
                this.iClickCount = i;
                if (i == 8) {
                    this.iClickCount = 0;
                    EventUtils.startActivityIfNotRuning(getContext(), "com.example.printinfo", "com.example.printinfo.MainActivity");
                }
                this.mHandler.removeMessages(1000);
                this.mHandler.sendEmptyMessageDelayed(1000, 2000L);
                break;
            case R.id.btnImportCarType /* -1609954767 */:
                File file = new File(usb_dir + "carType.xml");
                if (file.exists()) {
                    copyCarTypeFile(file, CarFactoryUtils.CUSTOMIZED_CAR_TYPE_CONFIG_DIR);
                } else {
                    Toast.makeText(getActivity().getApplicationContext(), getString(R.string.lbl_no_model_file), 1).show();
                }
                loadCarTypeInfo();
                break;
            case R.id.btnProtocol /* -1609954555 */:
                showAirProtocolPage();
                break;
            case R.id.btnReSetCarType /* -1609954540 */:
                File file2 = new File(CarFactoryUtils.CUSTOMIZED_CAR_TYPE_CONFIG_DIR);
                if (file2.exists()) {
                    file2.delete();
                }
                File file3 = new File("/mnt/privdata1/.zxwfactory/carType.xml");
                if (file3.exists()) {
                    copyCarTypeFile(file3, CarFactoryUtils.CUSTOMIZED_CAR_TYPE_CONFIG_DIR);
                }
                File file4 = new File("/mnt/privdata1/.zxwfactory/AirProtocol.xml");
                if (file4.exists()) {
                    copyCarTypeFile(file4, CarFactoryUtils.CUSTOMIZED_AIR_PROTOCOL_TYPE_CONFIG);
                }
                SystemClock.sleep(100L);
                loadCarTypeInfo();
                if (file3.exists() && (carGroupInfoArr = this.mCarGroupInfo) != null && carGroupInfoArr.length == 0) {
                    file3.delete();
                    break;
                }
                break;
            case R.id.btnSaveCarType /* -1609954460 */:
                saveCustomizedXmlCarTye();
                Toast.makeText(getActivity().getApplicationContext(), getString(R.string.lbl_save_ok), 1).show();
                loadCarTypeInfo();
                break;
        }
    }

    private void saveCustomizedXmlCarTye() {
        File file = new File(CarFactoryUtils.CUSTOMIZED_CAR_TYPE_CONFIG_DIR);
        int i = 0;
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
            file.setReadable(true, false);
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
            xmlSerializerNewSerializer.setOutput(fileOutputStream, "UTF-8");
            xmlSerializerNewSerializer.startDocument("UTF-8", false);
            xmlSerializerNewSerializer.startTag(null, "cartype");
            try {
                CarFactoryUtils.CarGroupInfo[] carGroupInfoArr = this.mCarGroupInfo;
                int length = carGroupInfoArr.length;
                int i2 = 0;
                while (i2 < length) {
                    CarFactoryUtils.CarGroupInfo carGroupInfo = carGroupInfoArr[i2];
                    if (carGroupInfo.isBrandIdSelected) {
                        xmlSerializerNewSerializer.startTag(null, "brand");
                        xmlSerializerNewSerializer.attribute(null, "id", "" + carGroupInfo.getBrandId());
                        for (int i3 = i; i3 < carGroupInfo.getCarGroupId().length; i3++) {
                            if (carGroupInfo.isCarSelected[i3]) {
                                xmlSerializerNewSerializer.startTag(null, "item");
                                xmlSerializerNewSerializer.attribute(null, "id", "" + carGroupInfo.getCarGroupId()[i3]);
                                xmlSerializerNewSerializer.endTag(null, "item");
                            }
                        }
                        xmlSerializerNewSerializer.endTag(null, "brand");
                    }
                    i2++;
                    i = 0;
                }
                xmlSerializerNewSerializer.endTag(null, "cartype");
                xmlSerializerNewSerializer.endDocument();
                xmlSerializerNewSerializer.flush();
                fileOutputStream.close();
            } catch (IOException e2) {
                e = e2;
                e.printStackTrace();
            }
        } catch (IOException e3) {
            e = e3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x007c A[Catch: IOException -> 0x009c, TRY_ENTER, TryCatch #17 {IOException -> 0x009c, blocks: (B:13:0x0035, B:51:0x007c, B:53:0x0081, B:55:0x0086, B:57:0x008b, B:63:0x0098, B:67:0x00a0, B:69:0x00a5, B:71:0x00aa), top: B:95:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0081 A[Catch: IOException -> 0x009c, TryCatch #17 {IOException -> 0x009c, blocks: (B:13:0x0035, B:51:0x007c, B:53:0x0081, B:55:0x0086, B:57:0x008b, B:63:0x0098, B:67:0x00a0, B:69:0x00a5, B:71:0x00aa), top: B:95:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:55:0x0086 A[Catch: IOException -> 0x009c, TryCatch #17 {IOException -> 0x009c, blocks: (B:13:0x0035, B:51:0x007c, B:53:0x0081, B:55:0x0086, B:57:0x008b, B:63:0x0098, B:67:0x00a0, B:69:0x00a5, B:71:0x00aa), top: B:95:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:57:0x008b A[Catch: IOException -> 0x009c, TRY_LEAVE, TryCatch #17 {IOException -> 0x009c, blocks: (B:13:0x0035, B:51:0x007c, B:53:0x0081, B:55:0x0086, B:57:0x008b, B:63:0x0098, B:67:0x00a0, B:69:0x00a5, B:71:0x00aa), top: B:95:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0098 A[Catch: IOException -> 0x009c, TRY_ENTER, TryCatch #17 {IOException -> 0x009c, blocks: (B:13:0x0035, B:51:0x007c, B:53:0x0081, B:55:0x0086, B:57:0x008b, B:63:0x0098, B:67:0x00a0, B:69:0x00a5, B:71:0x00aa), top: B:95:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:67:0x00a0 A[Catch: IOException -> 0x009c, TryCatch #17 {IOException -> 0x009c, blocks: (B:13:0x0035, B:51:0x007c, B:53:0x0081, B:55:0x0086, B:57:0x008b, B:63:0x0098, B:67:0x00a0, B:69:0x00a5, B:71:0x00aa), top: B:95:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:69:0x00a5 A[Catch: IOException -> 0x009c, TryCatch #17 {IOException -> 0x009c, blocks: (B:13:0x0035, B:51:0x007c, B:53:0x0081, B:55:0x0086, B:57:0x008b, B:63:0x0098, B:67:0x00a0, B:69:0x00a5, B:71:0x00aa), top: B:95:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:71:0x00aa A[Catch: IOException -> 0x009c, TRY_LEAVE, TryCatch #17 {IOException -> 0x009c, blocks: (B:13:0x0035, B:51:0x007c, B:53:0x0081, B:55:0x0086, B:57:0x008b, B:63:0x0098, B:67:0x00a0, B:69:0x00a5, B:71:0x00aa), top: B:95:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:81:0x00d1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x00d3 A[Catch: IOException -> 0x00cf, TryCatch #6 {IOException -> 0x00cf, blocks: (B:78:0x00cb, B:82:0x00d3, B:84:0x00d8, B:86:0x00dd), top: B:93:0x00cb }] */
    /* JADX WARN: Code duplicated, block: B:84:0x00d8 A[Catch: IOException -> 0x00cf, TryCatch #6 {IOException -> 0x00cf, blocks: (B:78:0x00cb, B:82:0x00d3, B:84:0x00d8, B:86:0x00dd), top: B:93:0x00cb }] */
    /* JADX WARN: Code duplicated, block: B:86:0x00dd A[Catch: IOException -> 0x00cf, TRY_LEAVE, TryCatch #6 {IOException -> 0x00cf, blocks: (B:78:0x00cb, B:82:0x00d3, B:84:0x00d8, B:86:0x00dd), top: B:93:0x00cb }] */
    /* JADX WARN: Code duplicated, block: B:93:0x00cb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.io.BufferedInputStream] */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23, types: [java.io.BufferedInputStream] */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.io.BufferedInputStream] */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.io.BufferedInputStream] */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17, types: [java.io.BufferedOutputStream] */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.io.BufferedOutputStream] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.io.BufferedOutputStream] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.io.BufferedOutputStream] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r8v11, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23, types: [java.io.FileOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.io.OutputStream] */
    public void copyCarTypeFile(File file, String str) throws Throwable {
        ?? bufferedOutputStream;
        ?? file2 = new File(str);
        file2.setReadable(true, false);
        FileInputStream fileInputStream = null;
        try {
            try {
                try {
                    FileInputStream fileInputStream2 = new FileInputStream((File) file);
                    try {
                        file = new FileOutputStream((File) file2);
                        try {
                            file2 = new BufferedInputStream(fileInputStream2);
                            try {
                                bufferedOutputStream = new BufferedOutputStream(file);
                                try {
                                    byte[] bArr = new byte[1024];
                                    for (int i = file2.read(bArr); i != -1; i = file2.read(bArr)) {
                                        bufferedOutputStream.write(bArr, 0, i);
                                    }
                                    bufferedOutputStream.flush();
                                    fileInputStream2.close();
                                    file.close();
                                    file2.close();
                                    bufferedOutputStream.close();
                                } catch (FileNotFoundException e) {
                                    e = e;
                                    fileInputStream = fileInputStream2;
                                    file2 = file2;
                                    bufferedOutputStream = bufferedOutputStream;
                                    file = file;
                                    e.printStackTrace();
                                    if (fileInputStream != null) {
                                        fileInputStream.close();
                                    }
                                    if (file != 0) {
                                        file.close();
                                    }
                                    if (file2 != 0) {
                                        file2.close();
                                    }
                                    if (bufferedOutputStream != 0) {
                                        bufferedOutputStream.close();
                                    }
                                } catch (IOException e2) {
                                    e = e2;
                                    fileInputStream = fileInputStream2;
                                    file2 = file2;
                                    bufferedOutputStream = bufferedOutputStream;
                                    file = file;
                                    e.printStackTrace();
                                    if (fileInputStream != null) {
                                        fileInputStream.close();
                                    }
                                    if (file != 0) {
                                        file.close();
                                    }
                                    if (file2 != 0) {
                                        file2.close();
                                    }
                                    if (bufferedOutputStream != 0) {
                                        bufferedOutputStream.close();
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    fileInputStream = fileInputStream2;
                                    if (fileInputStream != null) {
                                        try {
                                            fileInputStream.close();
                                            if (file != 0) {
                                                file.close();
                                            }
                                            if (file2 != 0) {
                                                file2.close();
                                            }
                                            if (bufferedOutputStream != 0) {
                                                bufferedOutputStream.close();
                                            }
                                        } catch (IOException e3) {
                                            e3.printStackTrace();
                                            throw th;
                                        }
                                    } else {
                                        if (file != 0) {
                                            file.close();
                                        }
                                        if (file2 != 0) {
                                            file2.close();
                                        }
                                        if (bufferedOutputStream != 0) {
                                            bufferedOutputStream.close();
                                        }
                                    }
                                    throw th;
                                }
                            } catch (FileNotFoundException e4) {
                                e = e4;
                                bufferedOutputStream = 0;
                            } catch (IOException e5) {
                                e = e5;
                                bufferedOutputStream = 0;
                            } catch (Throwable th2) {
                                th = th2;
                                bufferedOutputStream = 0;
                            }
                        } catch (FileNotFoundException e6) {
                            e = e6;
                            file2 = 0;
                            file = file;
                            bufferedOutputStream = file2;
                            fileInputStream = fileInputStream2;
                            file2 = file2;
                            bufferedOutputStream = bufferedOutputStream;
                            file = file;
                            e.printStackTrace();
                            if (fileInputStream != null) {
                                fileInputStream.close();
                            }
                            if (file != 0) {
                                file.close();
                            }
                            if (file2 != 0) {
                                file2.close();
                            }
                            if (bufferedOutputStream != 0) {
                                bufferedOutputStream.close();
                            }
                            Toast.makeText(getActivity().getApplicationContext(), getString(R.string.lbl_the_table_was_successfully_imported), 1).show();
                        } catch (IOException e7) {
                            e = e7;
                            file2 = 0;
                            file = file;
                            bufferedOutputStream = file2;
                            fileInputStream = fileInputStream2;
                            file2 = file2;
                            bufferedOutputStream = bufferedOutputStream;
                            file = file;
                            e.printStackTrace();
                            if (fileInputStream != null) {
                                fileInputStream.close();
                            }
                            if (file != 0) {
                                file.close();
                            }
                            if (file2 != 0) {
                                file2.close();
                            }
                            if (bufferedOutputStream != 0) {
                                bufferedOutputStream.close();
                            }
                            Toast.makeText(getActivity().getApplicationContext(), getString(R.string.lbl_the_table_was_successfully_imported), 1).show();
                        } catch (Throwable th3) {
                            th = th3;
                            file2 = 0;
                            file = file;
                            bufferedOutputStream = file2;
                            fileInputStream = fileInputStream2;
                            if (fileInputStream != null) {
                                fileInputStream.close();
                                if (file != 0) {
                                    file.close();
                                }
                                if (file2 != 0) {
                                    file2.close();
                                }
                                if (bufferedOutputStream != 0) {
                                    bufferedOutputStream.close();
                                }
                            } else {
                                if (file != 0) {
                                    file.close();
                                }
                                if (file2 != 0) {
                                    file2.close();
                                }
                                if (bufferedOutputStream != 0) {
                                    bufferedOutputStream.close();
                                }
                            }
                            throw th;
                        }
                    } catch (FileNotFoundException e8) {
                        e = e8;
                        file = 0;
                        file2 = 0;
                    } catch (IOException e9) {
                        e = e9;
                        file = 0;
                        file2 = 0;
                    } catch (Throwable th4) {
                        th = th4;
                        file = 0;
                        file2 = 0;
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
            } catch (FileNotFoundException e10) {
                e = e10;
                file = 0;
                file2 = 0;
                bufferedOutputStream = 0;
            } catch (IOException e11) {
                e = e11;
                file = 0;
                file2 = 0;
                bufferedOutputStream = 0;
            } catch (Throwable th6) {
                th = th6;
                file = 0;
                file2 = 0;
                bufferedOutputStream = 0;
            }
        } catch (IOException e12) {
            e12.printStackTrace();
        }
        Toast.makeText(getActivity().getApplicationContext(), getString(R.string.lbl_the_table_was_successfully_imported), 1).show();
    }

    private class CarTypeAdapter extends BaseAdapter implements AdapterView.OnItemClickListener, CompoundButton.OnCheckedChangeListener {
        private CarTypeAdapter() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            if (FactoryCarType.this.mCarGroupInfo == null || FactoryCarType.this.mCarGroupInfo.length == 0) {
                return 0;
            }
            return FactoryCarType.this.mCarGroupInfo[FactoryCarType.this.mBrandSelected].getCarGroupId().length;
        }

        @Override // android.widget.Adapter
        public Object getItem(int position) {
            if (FactoryCarType.this.mCarGroupInfo == null || FactoryCarType.this.mCarGroupInfo.length == 0) {
                return null;
            }
            return Integer.valueOf(FactoryCarType.this.mCarGroupInfo[FactoryCarType.this.mBrandSelected].getCarGroupId()[position]);
        }

        @Override // android.widget.Adapter
        public long getItemId(int position) {
            return FactoryCarType.this.mCarGroupInfo[FactoryCarType.this.mBrandSelected].getCarGroupId()[position];
        }

        @Override // android.widget.Adapter
        public View getView(final int position, View convertView, ViewGroup parent) {
            if (convertView == null) {
                convertView = FactoryCarType.this.getActivity().getLayoutInflater().inflate(R.layout.car_type_item, (ViewGroup) null);
            }
            CheckBox checkBox = (CheckBox) convertView.findViewById(R.id.chkItemSelected);
            if (checkBox != null) {
                checkBox.setVisibility(FactoryCarType.this.bEnableCustomize ? 0 : 8);
                checkBox.setTag(Integer.valueOf(position));
                checkBox.setChecked(FactoryCarType.this.mCarGroupInfo[FactoryCarType.this.mBrandSelected].isCarSelected[position]);
                checkBox.setOnCheckedChangeListener(this);
            }
            TextView textView = (TextView) convertView.findViewById(R.id.TvCarTypeInfor);
            RelativeLayout relativeLayout = (RelativeLayout) convertView.findViewById(R.id.LytLstItemRoot);
            if (FactoryCarType.this.mCarSelected == position) {
                relativeLayout.setBackgroundColor(-6495626);
            } else {
                relativeLayout.setBackgroundColor(0);
            }
            int length = FactoryCarType.this.getResources().getStringArray(R.array.carType).length;
            if (FactoryCarType.this.mCarGroupInfo != null && position < FactoryCarType.this.mCarGroupInfo[FactoryCarType.this.mBrandSelected].getCarGroupId().length && ((Integer) getItem(position)).intValue() < length) {
                textView.setText(FactoryCarType.this.getResources().getStringArray(R.array.carType)[((Integer) getItem(position)).intValue()]);
            }
            FactoryCarType factoryCarType = FactoryCarType.this;
            factoryCarType.iLogoSelected = factoryCarType.mCarGroupInfo[FactoryCarType.this.mBrandSelected].getCarGroupId()[FactoryCarType.this.mCarSelected];
            if (FactoryCarType.this.mLvCarYearLst != null) {
                if (FactoryCarType.this.mLogoInfo == null || FactoryCarType.this.mLogoInfo.getCarInfo() == null || FactoryCarType.this.mLogoInfo.getCarInfo().length <= 0) {
                    FactoryCarType.this.mLvCarYearLst.setVisibility(8);
                } else {
                    FactoryCarType.this.mLvCarYearLst.setVisibility(0);
                }
            }
            return convertView;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
            if (!FactoryCarType.this.bEnableCustomize) {
                int i = FactoryCarType.this.mCarGroupInfo[FactoryCarType.this.mBrandSelected].getCarGroupId()[position];
                FactoryCarType factoryCarType = FactoryCarType.this;
                factoryCarType.mLogoInfo = factoryCarType.mCarFactory.getCarLogoInfo(i, FactoryCarType.this.mCustomerType);
                if (FactoryCarType.this.mLogoInfo == null || FactoryCarType.this.mLogoInfo.getCarInfo() == null || FactoryCarType.this.mLogoInfo.getCarInfo().length <= 0) {
                    if (FactoryCarType.this.mCarSelected == position) {
                        Intent intent = new Intent(FactoryCarType.this.getActivity(), (Class<?>) CarTypeSetActivity.class);
                        intent.putExtra(CarTypeSetActivity.EXTRA_CARTYPE_ID, FactoryCarType.this.mCarGroupInfo[FactoryCarType.this.mBrandSelected].getCarGroupId()[position]);
                        FactoryCarType.this.startActivityForResult(intent, 100);
                    }
                } else {
                    FactoryCarType factoryCarType2 = FactoryCarType.this;
                    factoryCarType2.mCarYearInfo = factoryCarType2.mCarFactory.getCarYearInfo();
                    FactoryCarType.this.mCarYearAdp.notifyDataSetChanged();
                }
                FactoryCarType.this.showTipString();
            } else {
                CheckBox checkBox = (CheckBox) view.findViewById(R.id.chkItemSelected);
                checkBox.setChecked(!checkBox.isChecked());
                if (FactoryCarType.this.mLogoInfo != null && FactoryCarType.this.mLogoInfo.getCarInfo() != null && FactoryCarType.this.mLogoInfo.getCarInfo().length > 0) {
                    FactoryCarType factoryCarType3 = FactoryCarType.this;
                    factoryCarType3.mCarYearInfo = factoryCarType3.mCarFactory.getCarYearInfo();
                    FactoryCarType.this.mCarYearAdp.notifyDataSetChanged();
                }
            }
            if (FactoryCarType.this.mCarSelected != position) {
                FactoryCarType.this.mCarSelected = position;
            }
            notifyDataSetChanged();
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            FactoryCarType.this.mCarGroupInfo[FactoryCarType.this.mBrandSelected].isCarSelected[((Integer) buttonView.getTag()).intValue()] = isChecked;
        }
    }

    private class CarBrandAdapter extends BaseAdapter implements AdapterView.OnItemClickListener, CompoundButton.OnCheckedChangeListener {
        @Override // android.widget.Adapter
        public long getItemId(int position) {
            return position;
        }

        private CarBrandAdapter() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            if (FactoryCarType.this.mCarGroupInfo == null) {
                return 0;
            }
            return FactoryCarType.this.mCarGroupInfo.length;
        }

        @Override // android.widget.Adapter
        public Object getItem(int position) {
            if (FactoryCarType.this.mCarGroupInfo == null) {
                return null;
            }
            return FactoryCarType.this.mCarGroupInfo[position];
        }

        @Override // android.widget.Adapter
        public View getView(final int position, View convertView, ViewGroup parent) {
            if (convertView == null) {
                convertView = FactoryCarType.this.getActivity().getLayoutInflater().inflate(R.layout.car_type_item, (ViewGroup) null);
            }
            CheckBox checkBox = (CheckBox) convertView.findViewById(R.id.chkItemSelected);
            if (checkBox != null) {
                checkBox.setVisibility(FactoryCarType.this.bEnableCustomize ? 0 : 8);
                checkBox.setTag(Integer.valueOf(position));
                checkBox.setChecked(FactoryCarType.this.mCarGroupInfo[position].isBrandIdSelected);
                checkBox.setOnCheckedChangeListener(this);
            }
            TextView textView = (TextView) convertView.findViewById(R.id.TvCarTypeInfor);
            RelativeLayout relativeLayout = (RelativeLayout) convertView.findViewById(R.id.LytLstItemRoot);
            if (FactoryCarType.this.mBrandSelected == position) {
                relativeLayout.setBackgroundColor(-6495626);
            } else {
                relativeLayout.setBackgroundColor(0);
            }
            int length = FactoryCarType.this.getResources().getStringArray(R.array.carBrand).length;
            if (getItem(position) != null && position < FactoryCarType.this.mCarGroupInfo.length && position < length) {
                textView.setText(FactoryCarType.this.getResources().getStringArray(R.array.carBrand)[((CarFactoryUtils.CarGroupInfo) getItem(position)).getBrandId()]);
            }
            return convertView;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
            if (FactoryCarType.this.mBrandSelected != position) {
                FactoryCarType.this.mBrandSelected = position;
                FactoryCarType.this.mCarSelected = 0;
                notifyDataSetChanged();
                FactoryCarType.this.mCarTypeAdp.notifyDataSetChanged();
                FactoryCarType factoryCarType = FactoryCarType.this;
                factoryCarType.mLogoInfo = factoryCarType.mCarFactory.getCarLogoInfo(FactoryCarType.this.mCarGroupInfo[FactoryCarType.this.mBrandSelected].getCarGroupId()[FactoryCarType.this.mCarSelected], FactoryCarType.this.mCustomerType);
                FactoryCarType factoryCarType2 = FactoryCarType.this;
                factoryCarType2.mCarYearInfo = factoryCarType2.mCarFactory.getCarYearInfo();
                FactoryCarType.this.mCarYearAdp.notifyDataSetChanged();
            }
            if (FactoryCarType.this.bEnableCustomize) {
                CheckBox checkBox = (CheckBox) view.findViewById(R.id.chkItemSelected);
                checkBox.setChecked(!checkBox.isChecked());
            }
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            FactoryCarType.this.mCarGroupInfo[((Integer) buttonView.getTag()).intValue()].isBrandIdSelected = isChecked;
        }
    }

    private class CarYearAdapter extends BaseAdapter implements AdapterView.OnItemClickListener, CompoundButton.OnCheckedChangeListener {
        @Override // android.widget.Adapter
        public long getItemId(int position) {
            return position;
        }

        private CarYearAdapter() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            if (FactoryCarType.this.mCarYearInfo == null) {
                return 0;
            }
            return FactoryCarType.this.mCarYearInfo.length;
        }

        @Override // android.widget.Adapter
        public Object getItem(int position) {
            if (FactoryCarType.this.mCarYearInfo == null || FactoryCarType.this.mCarYearInfo.length == 0) {
                return null;
            }
            return FactoryCarType.this.mCarYearInfo[position];
        }

        @Override // android.widget.Adapter
        public View getView(final int position, View convertView, ViewGroup parent) {
            int carAirInfo;
            if (convertView == null) {
                convertView = FactoryCarType.this.getActivity().getLayoutInflater().inflate(R.layout.car_type_item, (ViewGroup) null);
            }
            CheckBox checkBox = (CheckBox) convertView.findViewById(R.id.chkItemSelected);
            if (checkBox != null) {
                checkBox.setVisibility(8);
                checkBox.setTag(Integer.valueOf(position));
                try {
                    carAirInfo = FactoryCarType.this.getCarAirInfo();
                } catch (Exception e) {
                    e.printStackTrace();
                    carAirInfo = 0;
                }
                checkBox.setChecked(carAirInfo == position);
                checkBox.setOnCheckedChangeListener(this);
            }
            TextView textView = (TextView) convertView.findViewById(R.id.TvCarTypeInfor);
            RelativeLayout relativeLayout = (RelativeLayout) convertView.findViewById(R.id.LytLstItemRoot);
            if (FactoryCarType.this.mCarYearSelected == position && FactoryCarType.this.mLogoType == FactoryCarType.this.iLogoSelected) {
                relativeLayout.setBackgroundColor(-6495626);
            } else {
                relativeLayout.setBackgroundColor(0);
            }
            if (FactoryCarType.this.mCarYearInfo != null && position < FactoryCarType.this.mCarYearInfo.length) {
                textView.setText(((CarFactoryUtils.CarYearInfo) getItem(position)).getCarInfo());
            }
            return convertView;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
            if (!FactoryCarType.this.bEnableCustomize) {
                Intent intent = new Intent(FactoryCarType.this.getActivity(), (Class<?>) CarTypeSetActivity.class);
                intent.putExtra(CarTypeSetActivity.EXTRA_CARTYPE_ID, FactoryCarType.this.iLogoSelected);
                intent.putExtra(CarTypeSetActivity.EXTRA_CARYEAR_ID, position);
                FactoryCarType.this.startActivityForResult(intent, 100);
            } else {
                CheckBox checkBox = (CheckBox) view.findViewById(R.id.chkItemSelected);
                checkBox.setChecked(!checkBox.isChecked());
            }
            if (FactoryCarType.this.mCarYearSelected != position) {
                FactoryCarType.this.mCarYearSelected = position;
                notifyDataSetChanged();
            }
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            ((Integer) buttonView.getTag()).intValue();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 0) {
            if (resultCode == -1) {
                setSelectedCarAirInfo(data.getIntExtra(AirProtocolDialog.EXTRA_AIR_SUPPLIER_KEY, 0));
            }
        } else if (requestCode == 100 && resultCode == -1) {
            this.mCarTypeInfor.setText(getResources().getStringArray(R.array.carType)[this.mCarGroupInfo[this.mBrandSelected].getCarGroupId()[this.mCarSelected]]);
            try {
                this.mApp.getEvtService().sendFactorySet();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void setEnableCustomize(boolean enable) {
        this.bEnableCustomize = enable;
    }

    public int getCarAirInfo() {
        if (this.mLogoInfo.getKeyName() != null) {
            return this.mSysProvider.getRecordInteger(this.mLogoInfo.getKeyName(), 0);
        }
        return 0;
    }

    public void setCarAirInfo(int infoId) {
        if (this.mLogoInfo.getKeyName() != null) {
            this.mSysProvider.updateRecord(this.mLogoInfo.getKeyName(), "" + infoId);
            this.mSysProvider.updateRecord("Sys_CarInfor_ID", "" + infoId);
        } else {
            this.mSysProvider.updateRecord("Sys_CarInfor_ID", AtmosphereMainActivity.FRAGMENT_COLOR_PAGE);
        }
    }

    public void setSelectedCarAirInfo(int position) {
        this.mAirSupplierID = position;
        TextView textView = this.mTvProtocol;
        if (textView != null) {
            String[] strArr = this.mProtocolList;
            if (strArr.length > position) {
                textView.setText(strArr[position]);
            }
        }
        this.mSysProvider.updateRecord("Sys_camry_air_Supplier_id", "" + this.mAirSupplierID);
        this.mLogoType = this.mSysProvider.getRecordInteger("Sys_LogoType", 0);
        this.mCarYear = this.mSysProvider.getRecordInteger("Sys_CarInfor_ID", 0);
    }

    private void showAirProtocolPage() {
        Intent intent = new Intent(getContext(), (Class<?>) AirProtocolDialog.class);
        intent.putExtra(AirProtocolDialog.EXTRA_ENABLE_CUSTOMIZE, this.bEnableCustomize);
        intent.putExtra(AirProtocolDialog.EXTRA_AIR_SUPPLIER_KEY, this.mAirSupplierID);
        startActivityForResult(intent, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showTipString() {
        Toast toast = this.mTip;
        if (toast != null) {
            toast.cancel();
        }
        Log.i(TAG, "showTipString mTip: " + this.mTip);
        this.mTip = new Toast(getActivity().getApplicationContext());
        View viewInflate = ((LayoutInflater) getActivity().getApplicationContext().getSystemService("layout_inflater")).inflate(R.layout.layout_custom_toast_cartype_select, (ViewGroup) null);
        this.mTip.setGravity(GravityCompat.END, 0, EventUtils.CARTYPE_Xtrail_OLD);
        this.mTip.setView(viewInflate);
        this.mTip.setDuration(0);
        this.mTip.show();
    }
}
