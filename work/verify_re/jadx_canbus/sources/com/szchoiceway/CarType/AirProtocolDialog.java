package com.szchoiceway.CarType;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Point;
import android.os.Bundle;
import android.util.Log;
import android.util.Xml;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.szchoiceway.canbus.CanApp;
import com.szchoiceway.canbus.R;
import com.szchoiceway.utils.ChUIUtil;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import org.xmlpull.v1.XmlSerializer;

/* JADX INFO: loaded from: classes.dex */
public class AirProtocolDialog extends Activity {
    public static final String EXTRA_AIR_SUPPLIER_KEY = "extra_AirSupplier_Key";
    public static final String EXTRA_ENABLE_CUSTOMIZE = "extra_enable_customize";
    public static final String TAG = "AirProtocolDialog";
    private CarFactoryUtils mCarFactory;
    private String[] mProtocolList;
    private boolean bEnableCustomize = false;
    private int mAirSupplierSelected = 0;
    private ListView mLvAirProtocolLst = null;
    private AirProtocolAdapter mAirProtocolAdp = new AirProtocolAdapter();
    public CarFactoryUtils.AirProtocolGroupInfo[] mAirGroupInfo = null;
    private int mUINumber = 0;

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.mUINumber = ((CanApp) getApplication()).getmUINumber();
        Log.i(TAG, "onCreate:mUINumber =  " + this.mUINumber);
        if (this.mUINumber == 108) {
            ChUIUtil.setDensity(this);
            ChUIUtil.syncCustomDensity(this, super.getResources(), ChUIUtil.mDensity);
        }
        setContentView(R.layout.car_type_air_protocol_dialog);
        if (this.mUINumber == 108) {
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            Display defaultDisplay = getWindowManager().getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            attributes.width = point.x;
            attributes.height = -2;
            getWindow().setAttributes(attributes);
        }
        Intent intent = getIntent();
        if (intent != null) {
            this.mAirSupplierSelected = intent.getIntExtra(EXTRA_AIR_SUPPLIER_KEY, 0);
            this.bEnableCustomize = intent.getBooleanExtra(EXTRA_ENABLE_CUSTOMIZE, this.bEnableCustomize);
        }
        initView();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        Log.i(TAG, "onDestroy: ");
        if (this.bEnableCustomize) {
            saveCustomizedXmlAirSupplerTye();
        }
    }

    private void initView() {
        if (this.mUINumber == 108) {
            int i = (int) (ChUIUtil.mDensity * 81.0f);
            Log.i("TAG", "onCreate:side size=  " + i);
            View viewFindViewById = findViewById(R.id.listAirProtocol);
            if (viewFindViewById != null) {
                ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) viewFindViewById.getLayoutParams();
                layoutParams.leftMargin = i;
                layoutParams.rightMargin = i;
                viewFindViewById.setLayoutParams(layoutParams);
            }
        }
        this.mCarFactory = new CarFactoryUtils(this);
        ListView listView = (ListView) findViewById(R.id.listAirProtocol);
        this.mLvAirProtocolLst = listView;
        if (listView != null) {
            listView.setAdapter((ListAdapter) this.mAirProtocolAdp);
            this.mLvAirProtocolLst.setOnItemClickListener(this.mAirProtocolAdp);
        }
        this.mCarFactory.loadAirProtocolType();
        this.mAirGroupInfo = this.mCarFactory.getAirProGroupInfo();
        String str = TAG;
        Log.i(str, "initView: mAirGroupInfo = " + this.mAirGroupInfo);
        if (this.mAirGroupInfo != null) {
            Log.i(str, "initView: mAirGroupInfo.length = " + this.mAirGroupInfo.length);
            if (this.mAirGroupInfo.length == 0) {
                File file = new File(CarFactoryUtils.CUSTOMIZED_AIR_PROTOCOL_TYPE_CONFIG);
                if (file.exists()) {
                    file.delete();
                }
                this.mCarFactory.loadAirProtocolType();
                this.mAirGroupInfo = this.mCarFactory.getAirProGroupInfo();
            }
            int i2 = 0;
            while (true) {
                CarFactoryUtils.AirProtocolGroupInfo[] airProtocolGroupInfoArr = this.mAirGroupInfo;
                if (i2 >= airProtocolGroupInfoArr.length) {
                    break;
                }
                if (this.mAirSupplierSelected == airProtocolGroupInfoArr[i2].getAirProtocolId()) {
                    this.mAirSupplierSelected = i2;
                    ListView listView2 = this.mLvAirProtocolLst;
                    if (listView2 != null) {
                        listView2.smoothScrollToPosition(i2);
                        this.mLvAirProtocolLst.setSelection(i2);
                    }
                }
                i2++;
            }
        }
        this.mAirProtocolAdp.notifyDataSetChanged();
    }

    private class AirProtocolAdapter extends BaseAdapter implements AdapterView.OnItemClickListener, CompoundButton.OnCheckedChangeListener {
        @Override // android.widget.Adapter
        public long getItemId(int position) {
            return position;
        }

        private AirProtocolAdapter() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            if (AirProtocolDialog.this.mAirGroupInfo == null) {
                return 0;
            }
            return AirProtocolDialog.this.mAirGroupInfo.length;
        }

        @Override // android.widget.Adapter
        public Object getItem(int position) {
            if (AirProtocolDialog.this.mAirGroupInfo == null) {
                return null;
            }
            return AirProtocolDialog.this.mAirGroupInfo[position];
        }

        @Override // android.widget.Adapter
        public View getView(final int position, View convertView, ViewGroup parent) {
            if (convertView == null) {
                convertView = AirProtocolDialog.this.getLayoutInflater().inflate(R.layout.car_type_item, (ViewGroup) null);
            }
            CheckBox checkBox = (CheckBox) convertView.findViewById(R.id.chkItemSelected);
            if (checkBox != null) {
                checkBox.setVisibility(AirProtocolDialog.this.bEnableCustomize ? 0 : 8);
                checkBox.setTag(Integer.valueOf(position));
                checkBox.setChecked(AirProtocolDialog.this.mAirGroupInfo[position].isAirIDSelected);
                checkBox.setOnCheckedChangeListener(this);
            }
            TextView textView = (TextView) convertView.findViewById(R.id.TvCarTypeInfor);
            RelativeLayout relativeLayout = (RelativeLayout) convertView.findViewById(R.id.LytLstItemRoot);
            if (AirProtocolDialog.this.mAirSupplierSelected == position) {
                relativeLayout.setBackgroundColor(-6495626);
            } else {
                relativeLayout.setBackgroundColor(0);
            }
            int length = AirProtocolDialog.this.getResources().getStringArray(R.array.AirProtocol).length;
            if (getItem(position) != null && position < AirProtocolDialog.this.mAirGroupInfo.length && position < length) {
                textView.setText(AirProtocolDialog.this.getResources().getStringArray(R.array.AirProtocol)[((CarFactoryUtils.AirProtocolGroupInfo) getItem(position)).getAirProtocolId()]);
            }
            return convertView;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
            if (AirProtocolDialog.this.mAirSupplierSelected != position) {
                AirProtocolDialog.this.mAirSupplierSelected = position;
                notifyDataSetChanged();
            }
            if (!AirProtocolDialog.this.bEnableCustomize) {
                Log.i(AirProtocolDialog.TAG, "onItemClick: mAirSupplierSelected " + AirProtocolDialog.this.mAirSupplierSelected);
                int airProtocolId = ((CarFactoryUtils.AirProtocolGroupInfo) getItem(AirProtocolDialog.this.mAirSupplierSelected)).getAirProtocolId();
                Log.i(AirProtocolDialog.TAG, "onItemClick: iAirID = " + airProtocolId);
                Intent intent = new Intent();
                intent.putExtra(AirProtocolDialog.EXTRA_AIR_SUPPLIER_KEY, airProtocolId);
                AirProtocolDialog.this.setResult(-1, intent);
                AirProtocolDialog.this.finish();
                return;
            }
            CheckBox checkBox = (CheckBox) view.findViewById(R.id.chkItemSelected);
            checkBox.setChecked(!checkBox.isChecked());
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            AirProtocolDialog.this.mAirGroupInfo[((Integer) buttonView.getTag()).intValue()].isAirIDSelected = isChecked;
        }
    }

    private void saveCustomizedXmlAirSupplerTye() {
        File file = new File(CarFactoryUtils.CUSTOMIZED_AIR_PROTOCOL_TYPE_CONFIG);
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
            xmlSerializerNewSerializer.startTag(null, "AirProtocol");
            for (CarFactoryUtils.AirProtocolGroupInfo airProtocolGroupInfo : this.mAirGroupInfo) {
                if (airProtocolGroupInfo.isAirIDSelected) {
                    xmlSerializerNewSerializer.startTag(null, "item");
                    xmlSerializerNewSerializer.attribute(null, "id", "" + airProtocolGroupInfo.getAirProtocolId());
                    xmlSerializerNewSerializer.endTag(null, "item");
                }
            }
            xmlSerializerNewSerializer.endTag(null, "AirProtocol");
            xmlSerializerNewSerializer.endDocument();
            xmlSerializerNewSerializer.flush();
            fileOutputStream.close();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        if (this.mUINumber == 108) {
            ChUIUtil.setDensity(this);
            ChUIUtil.syncCustomDensity(this, super.getResources(), ChUIUtil.mDensity);
        }
        return super.getResources();
    }
}
