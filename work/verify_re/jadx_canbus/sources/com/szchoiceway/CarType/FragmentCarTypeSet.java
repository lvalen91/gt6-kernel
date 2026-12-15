package com.szchoiceway.CarType;

import android.app.Activity;
import android.app.AlertDialog;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class FragmentCarTypeSet extends Fragment {
    private static final int EVT_END_COPY = 1;
    private static final int EVT_END_SETTING_LOGO = 2;
    private static final int EVT_PROCESS = 0;
    private static final int EVT_START_SETTING_LOGO_TIPS = 3;
    private AlertDialog mAlertDiaolog;
    private CarTypeListener mCarTypeListener;
    private CopyFileUtils mCopyFile;
    private ListView mImageList;
    private Spinner mLogoSpnnier;
    private View mMainView;
    private TextView mTextView;
    private ImageListAdapter mListAdapter = new ImageListAdapter();
    private int mLogoSetSelect = 0;
    private int mMainPageImageSelect = -1;
    private int mBootImageSelect = -1;
    private boolean isProcessRunning = false;
    private boolean isSettingLogoRunning = false;
    private boolean isSettingLogoSuccessful = false;
    private boolean isSettingMainLogoSuccessful = false;
    private AdapterView.OnItemSelectedListener mLogoSetItemSelectedListener = new AdapterView.OnItemSelectedListener() { // from class: com.szchoiceway.CarType.FragmentCarTypeSet.3
        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> parent) {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
            FragmentCarTypeSet.this.mLogoSetSelect = position;
            FragmentCarTypeSet.this.mListAdapter.notifyDataSetChanged();
        }
    };
    Handler mHandler = new Handler() { // from class: com.szchoiceway.CarType.FragmentCarTypeSet.4
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            int i = msg.what;
            if (i == 0) {
                FragmentCarTypeSet.this.mTextView.setText(String.format("%d%%", Integer.valueOf(FragmentCarTypeSet.this.mCopyFile.getProcess())));
                return;
            }
            if (i == 1) {
                FragmentCarTypeSet.this.mAlertDiaolog.dismiss();
                FragmentCarTypeSet.this.mAlertDiaolog = null;
                FragmentCarTypeSet.this.mListAdapter.notifyDataSetChanged();
                FragmentCarTypeSet.this.mCarTypeListener.setIsBootLogoLoaded(true);
                return;
            }
            if (i != 2) {
                if (i != 3) {
                    return;
                }
                ((TextView) FragmentCarTypeSet.this.mMainView.findViewById(R.id.tvWaittingTips)).setVisibility(0);
            } else {
                FragmentCarTypeSet fragmentCarTypeSet = FragmentCarTypeSet.this;
                fragmentCarTypeSet.showToast(fragmentCarTypeSet.isSettingLogoSuccessful | FragmentCarTypeSet.this.isSettingMainLogoSuccessful ? R.string.lbl_setting_logo_success : R.string.lbl_not_found_from_ext);
                FragmentCarTypeSet.this.isSettingLogoSuccessful = false;
                FragmentCarTypeSet.this.isSettingMainLogoSuccessful = false;
            }
        }
    };

    interface CarTypeListener {
        int getAirSupply();

        String getCarAirInfo();

        Bitmap getCarBootLogoBitmap(int index);

        String getCarInfo(int index);

        String[] getCarInfos();

        int getCarLogoPathCount();

        Bitmap getCarMainPageLogoBitmap(int index);

        int getCurCarYear();

        String getCurrCarInfo();

        String getLogoPath(int index);

        String getLogoSourceDir();

        int getLogoType();

        boolean saveMainPageLogo(Bitmap bitmap);

        void setCarAirInfo(int infoId);

        void setCarType();

        void setIsBootLogoLoaded(boolean isLoaded);

        boolean setLogo(Bitmap bitmap);

        boolean setLogo(String filename);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View viewInflate = inflater.inflate(R.layout.fragment_car_type_set, (ViewGroup) null);
        initView(viewInflate);
        this.mMainView = viewInflate;
        return viewInflate;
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

    private void initView(View view) {
        TextView textView = (TextView) view.findViewById(R.id.carType);
        if (getResources().getStringArray(R.array.carType).length > this.mCarTypeListener.getLogoType()) {
            textView.setText(getResources().getStringArray(R.array.carType)[this.mCarTypeListener.getLogoType()]);
        }
        TextView textView2 = (TextView) view.findViewById(R.id.tvCarInfo);
        if (this.mCarTypeListener.getCarInfos().length > 0) {
            String currCarInfo = this.mCarTypeListener.getCurrCarInfo();
            Log.i("TAG", "strInfo = " + currCarInfo);
            if (textView2 != null) {
                textView2.setText(currCarInfo);
            }
        }
        Spinner spinner = (Spinner) view.findViewById(R.id.logoSet);
        this.mLogoSpnnier = spinner;
        initSpnnier(spinner, new String[]{getResources().getString(R.string.lbl_car_logo_setting), getResources().getString(R.string.lbl_mainpage_logo_setting)}, this.mLogoSetItemSelectedListener);
        view.findViewById(R.id.btnOK).setOnClickListener(new View.OnClickListener() { // from class: com.szchoiceway.CarType.FragmentCarTypeSet.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (FragmentCarTypeSet.this.isSettingLogoRunning) {
                    return;
                }
                try {
                    new Thread(new Runnable() { // from class: com.szchoiceway.CarType.FragmentCarTypeSet.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (FragmentCarTypeSet.this.mBootImageSelect >= 0) {
                                FragmentCarTypeSet.this.mHandler.sendEmptyMessage(3);
                                FragmentCarTypeSet.this.isSettingLogoSuccessful = FragmentCarTypeSet.this.mCarTypeListener.setLogo((Bitmap) FragmentCarTypeSet.this.mListAdapter.getItem(FragmentCarTypeSet.this.mBootImageSelect));
                            }
                            if (FragmentCarTypeSet.this.mMainPageImageSelect >= 0) {
                                FragmentCarTypeSet.this.isSettingMainLogoSuccessful = FragmentCarTypeSet.this.mCarTypeListener.saveMainPageLogo(FragmentCarTypeSet.this.mCarTypeListener.getCarMainPageLogoBitmap(FragmentCarTypeSet.this.mMainPageImageSelect));
                            }
                            FragmentCarTypeSet.this.mCarTypeListener.setCarAirInfo(FragmentCarTypeSet.this.mCarTypeListener.getCurCarYear());
                            FragmentCarTypeSet.this.mCarTypeListener.setCarType();
                            FragmentCarTypeSet.this.getActivity().setResult(-1);
                            FragmentCarTypeSet.this.mHandler.sendEmptyMessage(2);
                            FragmentCarTypeSet.this.getActivity().finish();
                            FragmentCarTypeSet.this.isSettingLogoRunning = false;
                        }
                    }).start();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
        StringBuilder sb = new StringBuilder();
        FragmentActivity activity = getActivity();
        getActivity();
        final String string = sb.append(activity.getDir("logo", 0).getPath()).append("/").toString();
        final String logoSourceDir = this.mCarTypeListener.getLogoSourceDir();
        view.findViewById(R.id.btnLoadLogo).setOnClickListener(new View.OnClickListener() { // from class: com.szchoiceway.CarType.FragmentCarTypeSet.2
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (logoSourceDir == null) {
                    FragmentCarTypeSet.this.showToast(R.string.lbl_not_found_from_ext);
                    return;
                }
                if (FragmentCarTypeSet.this.isProcessRunning) {
                    return;
                }
                CopyFileUtils.deleteFileRecursive(new File(FragmentCarTypeSet.this.getActivity().getDir("logo", 0).getPath() + "/"));
                FragmentCarTypeSet.this.mCopyFile = new CopyFileUtils();
                FragmentCarTypeSet.this.mCopyFile.startCopy(logoSourceDir, string);
                FragmentCarTypeSet.this.initAlertDialog();
                new Thread(new Runnable() { // from class: com.szchoiceway.CarType.FragmentCarTypeSet.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        FragmentCarTypeSet.this.isProcessRunning = true;
                        while (FragmentCarTypeSet.this.mCopyFile.getProcess() != -1) {
                            FragmentCarTypeSet.this.mHandler.sendEmptyMessage(0);
                            try {
                                Thread.sleep(50L);
                            } catch (InterruptedException e) {
                                e.printStackTrace();
                            }
                        }
                        FragmentCarTypeSet.this.isProcessRunning = false;
                        FragmentCarTypeSet.this.mHandler.sendEmptyMessage(1);
                    }
                }).start();
            }
        });
        ListView listView = (ListView) view.findViewById(R.id.imgList);
        this.mImageList = listView;
        listView.setAdapter((ListAdapter) this.mListAdapter);
        this.mImageList.setOnItemClickListener(this.mListAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initAlertDialog() {
        if (this.mAlertDiaolog == null) {
            this.mAlertDiaolog = new AlertDialog.Builder(getActivity(), 3).create();
        }
        TextView textView = new TextView(getActivity());
        this.mTextView = textView;
        textView.setGravity(1);
        this.mTextView.setText("0%");
        AlertDialog alertDialogCreate = new AlertDialog.Builder(getActivity()).create();
        this.mAlertDiaolog = alertDialogCreate;
        alertDialogCreate.setTitle(getString(R.string.lbl_copy));
        this.mAlertDiaolog.setMessage(getString(R.string.lbl_copying));
        this.mAlertDiaolog.setView(this.mTextView);
        WindowManager.LayoutParams attributes = this.mAlertDiaolog.getWindow().getAttributes();
        attributes.width = -2;
        attributes.height = -2;
        attributes.gravity = 49;
        attributes.type = 2008;
        attributes.flags = EventUtils.CARTYPE_LC70_LC76;
        this.mAlertDiaolog.getWindow().setAttributes(attributes);
        this.mAlertDiaolog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showToast(int resId) {
        Toast toastMakeText = Toast.makeText(getActivity(), resId, 0);
        toastMakeText.setGravity(17, 0, 0);
        toastMakeText.show();
    }

    class ImageListAdapter extends BaseAdapter implements AdapterView.OnItemClickListener {
        @Override // android.widget.Adapter
        public long getItemId(int position) {
            return position;
        }

        ImageListAdapter() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return FragmentCarTypeSet.this.mCarTypeListener.getCarLogoPathCount();
        }

        @Override // android.widget.Adapter
        public Object getItem(int position) {
            return FragmentCarTypeSet.this.mCarTypeListener.getCarBootLogoBitmap(position);
        }

        @Override // android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            Bitmap carMainPageLogoBitmap;
            if (convertView == null) {
                View unused = FragmentCarTypeSet.this.mMainView;
                convertView = View.inflate(FragmentCarTypeSet.this.getActivity(), R.layout.item_imgview, null);
            }
            ((TextView) convertView.findViewById(R.id.imgText)).setText(FragmentCarTypeSet.this.mCarTypeListener.getCarInfo(position));
            ImageView imageView = (ImageView) convertView.findViewById(R.id.imgSrc);
            if (FragmentCarTypeSet.this.mLogoSetSelect == 0) {
                carMainPageLogoBitmap = FragmentCarTypeSet.this.mCarTypeListener.getCarBootLogoBitmap(position);
                if (carMainPageLogoBitmap != null) {
                    imageView.setRotation(90.0f);
                }
            } else {
                carMainPageLogoBitmap = FragmentCarTypeSet.this.mCarTypeListener.getCarMainPageLogoBitmap(position);
                imageView.setRotation(0.0f);
            }
            if (carMainPageLogoBitmap == null) {
                imageView.setImageResource(R.mipmap.ic_launcher);
            } else {
                imageView.setImageBitmap(carMainPageLogoBitmap);
            }
            CheckBox checkBox = (CheckBox) convertView.findViewById(R.id.imgCheck);
            boolean z = true;
            if (FragmentCarTypeSet.this.mLogoSetSelect != 0 ? FragmentCarTypeSet.this.mMainPageImageSelect != position : FragmentCarTypeSet.this.mBootImageSelect != position) {
                z = false;
            }
            checkBox.setChecked(z);
            return convertView;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
            CheckBox checkBox = (CheckBox) view.findViewById(R.id.imgCheck);
            checkBox.setChecked(!checkBox.isChecked());
            if (FragmentCarTypeSet.this.mLogoSetSelect == 0) {
                if (FragmentCarTypeSet.this.mBootImageSelect != position) {
                    FragmentCarTypeSet.this.mBootImageSelect = position;
                    notifyDataSetChanged();
                    return;
                } else {
                    if (checkBox.isChecked()) {
                        return;
                    }
                    FragmentCarTypeSet.this.mBootImageSelect = -1;
                    return;
                }
            }
            if (FragmentCarTypeSet.this.mMainPageImageSelect != position) {
                FragmentCarTypeSet.this.mMainPageImageSelect = position;
                notifyDataSetChanged();
            } else {
                if (checkBox.isChecked()) {
                    return;
                }
                FragmentCarTypeSet.this.mMainPageImageSelect = -1;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.mCarTypeListener = (CarTypeListener) activity;
    }
}
