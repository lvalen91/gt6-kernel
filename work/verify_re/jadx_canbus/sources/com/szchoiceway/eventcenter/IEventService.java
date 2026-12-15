package com.szchoiceway.eventcenter;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public interface IEventService extends IInterface {

    public static class Default implements IEventService {
        @Override // com.szchoiceway.eventcenter.IEventService
        public int GetBTStatus() throws RemoteException {
            return 0;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public boolean IsBackCarConneted() throws RemoteException {
            return false;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public boolean IsBrakeConneted() throws RemoteException {
            return false;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public boolean IsDiscConneted() throws RemoteException {
            return false;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public boolean IsHDMIConnected() throws RemoteException {
            return false;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public boolean IsMuteOn() throws RemoteException {
            return false;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public boolean IsUSBConnected() throws RemoteException {
            return false;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void SetCanVer(String VerInfor) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void SetCanVer2(String VerInfor) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void SetSndFreq(byte byFreqItem, byte byItemVal) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void WriteGammaParm(int iParm) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void addMessageListener(ICommunication comm) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void appySetting() throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void beep() throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void changeSetup(String key, String value) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void commitSetting() throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void enterCanUpgradeMode() throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void enterUpgradeMode() throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void exitCamAuxCallback(int camAuxmode) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void exitCanUpgradeMode() throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void exitCurMode(int mode) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void exitUpgradeMode() throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void forceCloseTVout(int controller) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public byte[] getAirData(int dataType, byte[] byData) throws RemoteException {
            return null;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public int[] getBALFADValue() throws RemoteException {
            return null;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public int getBTMusicStatus() throws RemoteException {
            return 0;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public ICameraService getCameraService() throws RemoteException {
            return null;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public String getCanVer() throws RemoteException {
            return null;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public String getCanVer2() throws RemoteException {
            return null;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public int getEQMode() throws RemoteException {
            return 0;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public byte[] getEqBMTFreValue() throws RemoteException {
            return null;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public byte[] getGyroData() throws RemoteException {
            return null;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public boolean getLoudness() throws RemoteException {
            return false;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public String getMCUVer() throws RemoteException {
            return null;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public int getMacanSignalState() throws RemoteException {
            return 0;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public byte getMainVolval() throws RemoteException {
            return (byte) 0;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public boolean getRadioAFState() throws RemoteException {
            return false;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public boolean getRadioAMSState() throws RemoteException {
            return false;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public boolean getRadioAPSState() throws RemoteException {
            return false;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public int getRadioBand() throws RemoteException {
            return 0;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public boolean getRadioDXLOCState() throws RemoteException {
            return false;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public int getRadioFreq() throws RemoteException {
            return 0;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public int[] getRadioFreqList() throws RemoteException {
            return null;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public boolean getRadioNoPTYState() throws RemoteException {
            return false;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public int getRadioNum() throws RemoteException {
            return 0;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public String getRadioPTYName() throws RemoteException {
            return null;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public int getRadioPTYNum() throws RemoteException {
            return 0;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public boolean getRadioPTYState() throws RemoteException {
            return false;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public boolean getRadioRDSState() throws RemoteException {
            return false;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public boolean getRadioSTMonoState() throws RemoteException {
            return false;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public boolean getRadioSteroIconState() throws RemoteException {
            return false;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public boolean getRadioTAState() throws RemoteException {
            return false;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public boolean getRadioTPIconState() throws RemoteException {
            return false;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public boolean getRadioTrafficState() throws RemoteException {
            return false;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public int getRightSighData() throws RemoteException {
            return 0;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public int[] getRotateCarPrevX() throws RemoteException {
            return null;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public int[] getRotateCarPrevY() throws RemoteException {
            return null;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public boolean getSettingBoolean(String key, boolean defValue) throws RemoteException {
            return false;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public float getSettingFloat(String key, float defValue) throws RemoteException {
            return 0.0f;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public int getSettingInt(String key, int defValue) throws RemoteException {
            return 0;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public long getSettingLong(String key, long defValue) throws RemoteException {
            return 0L;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public String getSettingString(String key, String defValue) throws RemoteException {
            return null;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public int getSndSWVol() throws RemoteException {
            return 0;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public int getValidCurFolder() throws RemoteException {
            return 0;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public int getValidCurTime() throws RemoteException {
            return 0;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public int getValidCurTrack() throws RemoteException {
            return 0;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public int getValidLoopMode() throws RemoteException {
            return 0;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public int getValidMode() throws RemoteException {
            return 0;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public String getValidModeAblumAllInfor() throws RemoteException {
            return null;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public String getValidModeAblumInfor() throws RemoteException {
            return null;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public String getValidModeArtistAllInfor() throws RemoteException {
            return null;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public String getValidModeArtistInfor() throws RemoteException {
            return null;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public boolean getValidModeFullscrState() throws RemoteException {
            return false;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public String getValidModeOtherInfor() throws RemoteException {
            return null;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public String getValidModeTitleAllInfor() throws RemoteException {
            return null;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public String getValidModeTitleInfor() throws RemoteException {
            return null;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public boolean getValidPlayState() throws RemoteException {
            return false;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public int getValidPlayStatus() throws RemoteException {
            return 0;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public int getValidRepeatMode() throws RemoteException {
            return 0;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public int getValidTotFolder() throws RemoteException {
            return 0;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public int getValidTotTime() throws RemoteException {
            return 0;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public int getValidTotTrack() throws RemoteException {
            return 0;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void initEventState() throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public boolean isCanUpgradeMode() throws RemoteException {
            return false;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public boolean isUpgradeMode() throws RemoteException {
            return false;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void notifyModeKeyEvt(int key) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void openTVout(int controller, boolean open) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void postRunModeActivity(int mode) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void putSettingBoolean(String key, boolean value) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void putSettingFloat(String key, float value) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void putSettingInt(String key, int value) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void putSettingLong(String key, long value) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void putSettingStr(String key, String value) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void responseCanUpgradeDataEvent(byte byData) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void responseCanUpgradeEvent(byte byData) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void responseCanUpgradeMode() throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void sendAudioValue(byte[] byData) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void sendBTState(int state) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void sendBackcarMod() throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void sendBacklight(byte dayLight, byte nightLight) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void sendBalFadValue(int bal, int fad) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public byte sendCanUpgradeData(byte[] data) throws RemoteException {
            return (byte) 0;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public boolean sendCanUpgradeMode() throws RemoteException {
            return false;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void sendCanbusData(byte[] byData) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void sendCanbusUpgradeData(byte[] byData) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void sendDVRKey(byte key) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void sendEQMode(int mode) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void sendFactorySet() throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public boolean sendMcuUpgradeData(long dataStartAddr, byte[] bydata, int startPos, int len, boolean lastFrame) throws RemoteException {
            return false;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public boolean sendMcuUpgradeMode() throws RemoteException {
            return false;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void sendMessageToServer(String msg) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void sendMode(int mode, boolean waitAck) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void sendMuteState(boolean mute) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void sendPlayState(boolean play) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void sendRadioKey(int key) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void sendResetDVD(boolean bReset) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void sendSetup(byte item, byte val) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void sendSndFreqArray(byte[] byData) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void sendSndSWVol(int vol) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void sendSoftWareReboot() throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void sendSystemKey(int key) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void sendSystemReset() throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void sendTVKey(int key) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void sendTVTouchBtnKey(int key) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void sendTouchPos(int x, int y, boolean down) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void sendUserFreq(int freq, boolean fmOrAm) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void sendVolState(boolean bMuteState, int Vol) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void sendWheelKey(int key) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void setCamAuxCallback(int camAuxmode, ICallbackfn cbfnCameraAux) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void setCameraChannel(String channel) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void setCanA5DataCallback(ICallbackfn cbfnCan) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void setCanA6DataCallback(ICallbackfn cbfnCan) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void setCurModeCallback(int mode, ICallbackfn cbfnCurMode) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void setGyroReset() throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void setRadioCallback(ICallbackfn cbfnRadio) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void setSystemBrightness() throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void setValidModeAllInfor(String titleInfor, String abluminfor, String artistinfor, int iCurTrack, int iTotTrack, int iCurFolder, int iTotFolder, int iCurTime, int iTotTime, int iLoopMode, int iRepeatMode, int iPlayStatus) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void setValidModeFullscrState(boolean state) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void setValidModeInfor(String titleInfor, String otherInfor, boolean playState) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public byte waitCanEnterUpgradeMode() throws RemoteException {
            return (byte) 0;
        }
    }

    int GetBTStatus() throws RemoteException;

    boolean IsBackCarConneted() throws RemoteException;

    boolean IsBrakeConneted() throws RemoteException;

    boolean IsDiscConneted() throws RemoteException;

    boolean IsHDMIConnected() throws RemoteException;

    boolean IsMuteOn() throws RemoteException;

    boolean IsUSBConnected() throws RemoteException;

    void SetCanVer(String VerInfor) throws RemoteException;

    void SetCanVer2(String VerInfor) throws RemoteException;

    void SetSndFreq(byte byFreqItem, byte byItemVal) throws RemoteException;

    void WriteGammaParm(int iParm) throws RemoteException;

    void addMessageListener(ICommunication comm) throws RemoteException;

    void appySetting() throws RemoteException;

    void beep() throws RemoteException;

    void changeSetup(String key, String value) throws RemoteException;

    void commitSetting() throws RemoteException;

    void enterCanUpgradeMode() throws RemoteException;

    void enterUpgradeMode() throws RemoteException;

    void exitCamAuxCallback(int camAuxmode) throws RemoteException;

    void exitCanUpgradeMode() throws RemoteException;

    void exitCurMode(int mode) throws RemoteException;

    void exitUpgradeMode() throws RemoteException;

    void forceCloseTVout(int controller) throws RemoteException;

    byte[] getAirData(int dataType, byte[] byData) throws RemoteException;

    int[] getBALFADValue() throws RemoteException;

    int getBTMusicStatus() throws RemoteException;

    ICameraService getCameraService() throws RemoteException;

    String getCanVer() throws RemoteException;

    String getCanVer2() throws RemoteException;

    int getEQMode() throws RemoteException;

    byte[] getEqBMTFreValue() throws RemoteException;

    byte[] getGyroData() throws RemoteException;

    boolean getLoudness() throws RemoteException;

    String getMCUVer() throws RemoteException;

    int getMacanSignalState() throws RemoteException;

    byte getMainVolval() throws RemoteException;

    boolean getRadioAFState() throws RemoteException;

    boolean getRadioAMSState() throws RemoteException;

    boolean getRadioAPSState() throws RemoteException;

    int getRadioBand() throws RemoteException;

    boolean getRadioDXLOCState() throws RemoteException;

    int getRadioFreq() throws RemoteException;

    int[] getRadioFreqList() throws RemoteException;

    boolean getRadioNoPTYState() throws RemoteException;

    int getRadioNum() throws RemoteException;

    String getRadioPTYName() throws RemoteException;

    int getRadioPTYNum() throws RemoteException;

    boolean getRadioPTYState() throws RemoteException;

    boolean getRadioRDSState() throws RemoteException;

    boolean getRadioSTMonoState() throws RemoteException;

    boolean getRadioSteroIconState() throws RemoteException;

    boolean getRadioTAState() throws RemoteException;

    boolean getRadioTPIconState() throws RemoteException;

    boolean getRadioTrafficState() throws RemoteException;

    int getRightSighData() throws RemoteException;

    int[] getRotateCarPrevX() throws RemoteException;

    int[] getRotateCarPrevY() throws RemoteException;

    boolean getSettingBoolean(String key, boolean defValue) throws RemoteException;

    float getSettingFloat(String key, float defValue) throws RemoteException;

    int getSettingInt(String key, int defValue) throws RemoteException;

    long getSettingLong(String key, long defValue) throws RemoteException;

    String getSettingString(String key, String defValue) throws RemoteException;

    int getSndSWVol() throws RemoteException;

    int getValidCurFolder() throws RemoteException;

    int getValidCurTime() throws RemoteException;

    int getValidCurTrack() throws RemoteException;

    int getValidLoopMode() throws RemoteException;

    int getValidMode() throws RemoteException;

    String getValidModeAblumAllInfor() throws RemoteException;

    String getValidModeAblumInfor() throws RemoteException;

    String getValidModeArtistAllInfor() throws RemoteException;

    String getValidModeArtistInfor() throws RemoteException;

    boolean getValidModeFullscrState() throws RemoteException;

    String getValidModeOtherInfor() throws RemoteException;

    String getValidModeTitleAllInfor() throws RemoteException;

    String getValidModeTitleInfor() throws RemoteException;

    boolean getValidPlayState() throws RemoteException;

    int getValidPlayStatus() throws RemoteException;

    int getValidRepeatMode() throws RemoteException;

    int getValidTotFolder() throws RemoteException;

    int getValidTotTime() throws RemoteException;

    int getValidTotTrack() throws RemoteException;

    void initEventState() throws RemoteException;

    boolean isCanUpgradeMode() throws RemoteException;

    boolean isUpgradeMode() throws RemoteException;

    void notifyModeKeyEvt(int key) throws RemoteException;

    void openTVout(int controller, boolean open) throws RemoteException;

    void postRunModeActivity(int mode) throws RemoteException;

    void putSettingBoolean(String key, boolean value) throws RemoteException;

    void putSettingFloat(String key, float value) throws RemoteException;

    void putSettingInt(String key, int value) throws RemoteException;

    void putSettingLong(String key, long value) throws RemoteException;

    void putSettingStr(String key, String value) throws RemoteException;

    void responseCanUpgradeDataEvent(byte byData) throws RemoteException;

    void responseCanUpgradeEvent(byte byData) throws RemoteException;

    void responseCanUpgradeMode() throws RemoteException;

    void sendAudioValue(byte[] byData) throws RemoteException;

    void sendBTState(int state) throws RemoteException;

    void sendBackcarMod() throws RemoteException;

    void sendBacklight(byte dayLight, byte nightLight) throws RemoteException;

    void sendBalFadValue(int bal, int fad) throws RemoteException;

    byte sendCanUpgradeData(byte[] data) throws RemoteException;

    boolean sendCanUpgradeMode() throws RemoteException;

    void sendCanbusData(byte[] byData) throws RemoteException;

    void sendCanbusUpgradeData(byte[] byData) throws RemoteException;

    void sendDVRKey(byte key) throws RemoteException;

    void sendEQMode(int mode) throws RemoteException;

    void sendFactorySet() throws RemoteException;

    boolean sendMcuUpgradeData(long dataStartAddr, byte[] bydata, int startPos, int len, boolean lastFrame) throws RemoteException;

    boolean sendMcuUpgradeMode() throws RemoteException;

    void sendMessageToServer(String msg) throws RemoteException;

    void sendMode(int mode, boolean waitAck) throws RemoteException;

    void sendMuteState(boolean mute) throws RemoteException;

    void sendPlayState(boolean play) throws RemoteException;

    void sendRadioKey(int key) throws RemoteException;

    void sendResetDVD(boolean bReset) throws RemoteException;

    void sendSetup(byte item, byte val) throws RemoteException;

    void sendSndFreqArray(byte[] byData) throws RemoteException;

    void sendSndSWVol(int vol) throws RemoteException;

    void sendSoftWareReboot() throws RemoteException;

    void sendSystemKey(int key) throws RemoteException;

    void sendSystemReset() throws RemoteException;

    void sendTVKey(int key) throws RemoteException;

    void sendTVTouchBtnKey(int key) throws RemoteException;

    void sendTouchPos(int x, int y, boolean down) throws RemoteException;

    void sendUserFreq(int freq, boolean fmOrAm) throws RemoteException;

    void sendVolState(boolean bMuteState, int Vol) throws RemoteException;

    void sendWheelKey(int key) throws RemoteException;

    void setCamAuxCallback(int camAuxmode, ICallbackfn cbfnCameraAux) throws RemoteException;

    void setCameraChannel(String channel) throws RemoteException;

    void setCanA5DataCallback(ICallbackfn cbfnCan) throws RemoteException;

    void setCanA6DataCallback(ICallbackfn cbfnCan) throws RemoteException;

    void setCurModeCallback(int mode, ICallbackfn cbfnCurMode) throws RemoteException;

    void setGyroReset() throws RemoteException;

    void setRadioCallback(ICallbackfn cbfnRadio) throws RemoteException;

    void setSystemBrightness() throws RemoteException;

    void setValidModeAllInfor(String titleInfor, String abluminfor, String artistinfor, int iCurTrack, int iTotTrack, int iCurFolder, int iTotFolder, int iCurTime, int iTotTime, int iLoopMode, int iRepeatMode, int iPlayStatus) throws RemoteException;

    void setValidModeFullscrState(boolean state) throws RemoteException;

    void setValidModeInfor(String titleInfor, String otherInfor, boolean playState) throws RemoteException;

    byte waitCanEnterUpgradeMode() throws RemoteException;

    public static abstract class Stub extends Binder implements IEventService {
        private static final String DESCRIPTOR = "com.szchoiceway.eventcenter.IEventService";
        static final int TRANSACTION_GetBTStatus = 89;
        static final int TRANSACTION_IsBackCarConneted = 88;
        static final int TRANSACTION_IsBrakeConneted = 119;
        static final int TRANSACTION_IsDiscConneted = 118;
        static final int TRANSACTION_IsHDMIConnected = 130;
        static final int TRANSACTION_IsMuteOn = 104;
        static final int TRANSACTION_IsUSBConnected = 120;
        static final int TRANSACTION_SetCanVer = 106;
        static final int TRANSACTION_SetCanVer2 = 112;
        static final int TRANSACTION_SetSndFreq = 107;
        static final int TRANSACTION_WriteGammaParm = 110;
        static final int TRANSACTION_addMessageListener = 133;
        static final int TRANSACTION_appySetting = 39;
        static final int TRANSACTION_beep = 7;
        static final int TRANSACTION_changeSetup = 78;
        static final int TRANSACTION_commitSetting = 38;
        static final int TRANSACTION_enterCanUpgradeMode = 79;
        static final int TRANSACTION_enterUpgradeMode = 71;
        static final int TRANSACTION_exitCamAuxCallback = 69;
        static final int TRANSACTION_exitCanUpgradeMode = 80;
        static final int TRANSACTION_exitCurMode = 31;
        static final int TRANSACTION_exitUpgradeMode = 72;
        static final int TRANSACTION_forceCloseTVout = 124;
        static final int TRANSACTION_getAirData = 49;
        static final int TRANSACTION_getBALFADValue = 54;
        static final int TRANSACTION_getBTMusicStatus = 113;
        static final int TRANSACTION_getCameraService = 56;
        static final int TRANSACTION_getCanVer = 105;
        static final int TRANSACTION_getCanVer2 = 136;
        static final int TRANSACTION_getEQMode = 55;
        static final int TRANSACTION_getEqBMTFreValue = 52;
        static final int TRANSACTION_getGyroData = 129;
        static final int TRANSACTION_getLoudness = 53;
        static final int TRANSACTION_getMCUVer = 32;
        static final int TRANSACTION_getMacanSignalState = 111;
        static final int TRANSACTION_getMainVolval = 103;
        static final int TRANSACTION_getRadioAFState = 20;
        static final int TRANSACTION_getRadioAMSState = 24;
        static final int TRANSACTION_getRadioAPSState = 25;
        static final int TRANSACTION_getRadioBand = 14;
        static final int TRANSACTION_getRadioDXLOCState = 23;
        static final int TRANSACTION_getRadioFreq = 12;
        static final int TRANSACTION_getRadioFreqList = 13;
        static final int TRANSACTION_getRadioNoPTYState = 137;
        static final int TRANSACTION_getRadioNum = 15;
        static final int TRANSACTION_getRadioPTYName = 19;
        static final int TRANSACTION_getRadioPTYNum = 18;
        static final int TRANSACTION_getRadioPTYState = 17;
        static final int TRANSACTION_getRadioRDSState = 16;
        static final int TRANSACTION_getRadioSTMonoState = 22;
        static final int TRANSACTION_getRadioSteroIconState = 26;
        static final int TRANSACTION_getRadioTAState = 21;
        static final int TRANSACTION_getRadioTPIconState = 27;
        static final int TRANSACTION_getRadioTrafficState = 28;
        static final int TRANSACTION_getRightSighData = 109;
        static final int TRANSACTION_getRotateCarPrevX = 138;
        static final int TRANSACTION_getRotateCarPrevY = 139;
        static final int TRANSACTION_getSettingBoolean = 40;
        static final int TRANSACTION_getSettingFloat = 41;
        static final int TRANSACTION_getSettingInt = 42;
        static final int TRANSACTION_getSettingLong = 43;
        static final int TRANSACTION_getSettingString = 44;
        static final int TRANSACTION_getSndSWVol = 58;
        static final int TRANSACTION_getValidCurFolder = 98;
        static final int TRANSACTION_getValidCurTime = 96;
        static final int TRANSACTION_getValidCurTrack = 94;
        static final int TRANSACTION_getValidLoopMode = 100;
        static final int TRANSACTION_getValidMode = 46;
        static final int TRANSACTION_getValidModeAblumAllInfor = 92;
        static final int TRANSACTION_getValidModeAblumInfor = 114;
        static final int TRANSACTION_getValidModeArtistAllInfor = 93;
        static final int TRANSACTION_getValidModeArtistInfor = 115;
        static final int TRANSACTION_getValidModeFullscrState = 87;
        static final int TRANSACTION_getValidModeOtherInfor = 64;
        static final int TRANSACTION_getValidModeTitleAllInfor = 91;
        static final int TRANSACTION_getValidModeTitleInfor = 63;
        static final int TRANSACTION_getValidPlayState = 65;
        static final int TRANSACTION_getValidPlayStatus = 102;
        static final int TRANSACTION_getValidRepeatMode = 101;
        static final int TRANSACTION_getValidTotFolder = 99;
        static final int TRANSACTION_getValidTotTime = 97;
        static final int TRANSACTION_getValidTotTrack = 95;
        static final int TRANSACTION_initEventState = 70;
        static final int TRANSACTION_isCanUpgradeMode = 83;
        static final int TRANSACTION_isUpgradeMode = 75;
        static final int TRANSACTION_notifyModeKeyEvt = 59;
        static final int TRANSACTION_openTVout = 123;
        static final int TRANSACTION_postRunModeActivity = 121;
        static final int TRANSACTION_putSettingBoolean = 37;
        static final int TRANSACTION_putSettingFloat = 36;
        static final int TRANSACTION_putSettingInt = 34;
        static final int TRANSACTION_putSettingLong = 35;
        static final int TRANSACTION_putSettingStr = 33;
        static final int TRANSACTION_responseCanUpgradeDataEvent = 128;
        static final int TRANSACTION_responseCanUpgradeEvent = 127;
        static final int TRANSACTION_responseCanUpgradeMode = 126;
        static final int TRANSACTION_sendAudioValue = 50;
        static final int TRANSACTION_sendBTState = 11;
        static final int TRANSACTION_sendBackcarMod = 47;
        static final int TRANSACTION_sendBacklight = 60;
        static final int TRANSACTION_sendBalFadValue = 51;
        static final int TRANSACTION_sendCanUpgradeData = 82;
        static final int TRANSACTION_sendCanUpgradeMode = 81;
        static final int TRANSACTION_sendCanbusData = 48;
        static final int TRANSACTION_sendCanbusUpgradeData = 125;
        static final int TRANSACTION_sendDVRKey = 67;
        static final int TRANSACTION_sendEQMode = 5;
        static final int TRANSACTION_sendFactorySet = 76;
        static final int TRANSACTION_sendMcuUpgradeData = 74;
        static final int TRANSACTION_sendMcuUpgradeMode = 73;
        static final int TRANSACTION_sendMessageToServer = 134;
        static final int TRANSACTION_sendMode = 1;
        static final int TRANSACTION_sendMuteState = 8;
        static final int TRANSACTION_sendPlayState = 9;
        static final int TRANSACTION_sendRadioKey = 2;
        static final int TRANSACTION_sendResetDVD = 117;
        static final int TRANSACTION_sendSetup = 10;
        static final int TRANSACTION_sendSndFreqArray = 108;
        static final int TRANSACTION_sendSndSWVol = 57;
        static final int TRANSACTION_sendSoftWareReboot = 135;
        static final int TRANSACTION_sendSystemKey = 4;
        static final int TRANSACTION_sendSystemReset = 116;
        static final int TRANSACTION_sendTVKey = 3;
        static final int TRANSACTION_sendTVTouchBtnKey = 61;
        static final int TRANSACTION_sendTouchPos = 45;
        static final int TRANSACTION_sendUserFreq = 6;
        static final int TRANSACTION_sendVolState = 77;
        static final int TRANSACTION_sendWheelKey = 85;
        static final int TRANSACTION_setCamAuxCallback = 66;
        static final int TRANSACTION_setCameraChannel = 122;
        static final int TRANSACTION_setCanA5DataCallback = 132;
        static final int TRANSACTION_setCanA6DataCallback = 131;
        static final int TRANSACTION_setCurModeCallback = 30;
        static final int TRANSACTION_setGyroReset = 140;
        static final int TRANSACTION_setRadioCallback = 29;
        static final int TRANSACTION_setSystemBrightness = 68;
        static final int TRANSACTION_setValidModeAllInfor = 90;
        static final int TRANSACTION_setValidModeFullscrState = 86;
        static final int TRANSACTION_setValidModeInfor = 62;
        static final int TRANSACTION_waitCanEnterUpgradeMode = 84;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static IEventService asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IEventService)) {
                return (IEventService) iInterfaceQueryLocalInterface;
            }
            return new Proxy(obj);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1598968902) {
                parcel2.writeString(DESCRIPTOR);
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface(DESCRIPTOR);
                    sendMode(parcel.readInt(), parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 2:
                    parcel.enforceInterface(DESCRIPTOR);
                    sendRadioKey(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 3:
                    parcel.enforceInterface(DESCRIPTOR);
                    sendTVKey(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 4:
                    parcel.enforceInterface(DESCRIPTOR);
                    sendSystemKey(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 5:
                    parcel.enforceInterface(DESCRIPTOR);
                    sendEQMode(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 6:
                    parcel.enforceInterface(DESCRIPTOR);
                    sendUserFreq(parcel.readInt(), parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 7:
                    parcel.enforceInterface(DESCRIPTOR);
                    beep();
                    parcel2.writeNoException();
                    return true;
                case 8:
                    parcel.enforceInterface(DESCRIPTOR);
                    sendMuteState(parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 9:
                    parcel.enforceInterface(DESCRIPTOR);
                    sendPlayState(parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 10:
                    parcel.enforceInterface(DESCRIPTOR);
                    sendSetup(parcel.readByte(), parcel.readByte());
                    parcel2.writeNoException();
                    return true;
                case 11:
                    parcel.enforceInterface(DESCRIPTOR);
                    sendBTState(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 12:
                    parcel.enforceInterface(DESCRIPTOR);
                    int radioFreq = getRadioFreq();
                    parcel2.writeNoException();
                    parcel2.writeInt(radioFreq);
                    return true;
                case 13:
                    parcel.enforceInterface(DESCRIPTOR);
                    int[] radioFreqList = getRadioFreqList();
                    parcel2.writeNoException();
                    parcel2.writeIntArray(radioFreqList);
                    return true;
                case 14:
                    parcel.enforceInterface(DESCRIPTOR);
                    int radioBand = getRadioBand();
                    parcel2.writeNoException();
                    parcel2.writeInt(radioBand);
                    return true;
                case 15:
                    parcel.enforceInterface(DESCRIPTOR);
                    int radioNum = getRadioNum();
                    parcel2.writeNoException();
                    parcel2.writeInt(radioNum);
                    return true;
                case 16:
                    parcel.enforceInterface(DESCRIPTOR);
                    boolean radioRDSState = getRadioRDSState();
                    parcel2.writeNoException();
                    parcel2.writeInt(radioRDSState ? 1 : 0);
                    return true;
                case 17:
                    parcel.enforceInterface(DESCRIPTOR);
                    boolean radioPTYState = getRadioPTYState();
                    parcel2.writeNoException();
                    parcel2.writeInt(radioPTYState ? 1 : 0);
                    return true;
                case 18:
                    parcel.enforceInterface(DESCRIPTOR);
                    int radioPTYNum = getRadioPTYNum();
                    parcel2.writeNoException();
                    parcel2.writeInt(radioPTYNum);
                    return true;
                case 19:
                    parcel.enforceInterface(DESCRIPTOR);
                    String radioPTYName = getRadioPTYName();
                    parcel2.writeNoException();
                    parcel2.writeString(radioPTYName);
                    return true;
                case 20:
                    parcel.enforceInterface(DESCRIPTOR);
                    boolean radioAFState = getRadioAFState();
                    parcel2.writeNoException();
                    parcel2.writeInt(radioAFState ? 1 : 0);
                    return true;
                case 21:
                    parcel.enforceInterface(DESCRIPTOR);
                    boolean radioTAState = getRadioTAState();
                    parcel2.writeNoException();
                    parcel2.writeInt(radioTAState ? 1 : 0);
                    return true;
                case 22:
                    parcel.enforceInterface(DESCRIPTOR);
                    boolean radioSTMonoState = getRadioSTMonoState();
                    parcel2.writeNoException();
                    parcel2.writeInt(radioSTMonoState ? 1 : 0);
                    return true;
                case 23:
                    parcel.enforceInterface(DESCRIPTOR);
                    boolean radioDXLOCState = getRadioDXLOCState();
                    parcel2.writeNoException();
                    parcel2.writeInt(radioDXLOCState ? 1 : 0);
                    return true;
                case 24:
                    parcel.enforceInterface(DESCRIPTOR);
                    boolean radioAMSState = getRadioAMSState();
                    parcel2.writeNoException();
                    parcel2.writeInt(radioAMSState ? 1 : 0);
                    return true;
                case 25:
                    parcel.enforceInterface(DESCRIPTOR);
                    boolean radioAPSState = getRadioAPSState();
                    parcel2.writeNoException();
                    parcel2.writeInt(radioAPSState ? 1 : 0);
                    return true;
                case 26:
                    parcel.enforceInterface(DESCRIPTOR);
                    boolean radioSteroIconState = getRadioSteroIconState();
                    parcel2.writeNoException();
                    parcel2.writeInt(radioSteroIconState ? 1 : 0);
                    return true;
                case 27:
                    parcel.enforceInterface(DESCRIPTOR);
                    boolean radioTPIconState = getRadioTPIconState();
                    parcel2.writeNoException();
                    parcel2.writeInt(radioTPIconState ? 1 : 0);
                    return true;
                case 28:
                    parcel.enforceInterface(DESCRIPTOR);
                    boolean radioTrafficState = getRadioTrafficState();
                    parcel2.writeNoException();
                    parcel2.writeInt(radioTrafficState ? 1 : 0);
                    return true;
                case 29:
                    parcel.enforceInterface(DESCRIPTOR);
                    setRadioCallback(ICallbackfn.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 30:
                    parcel.enforceInterface(DESCRIPTOR);
                    setCurModeCallback(parcel.readInt(), ICallbackfn.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 31:
                    parcel.enforceInterface(DESCRIPTOR);
                    exitCurMode(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 32:
                    parcel.enforceInterface(DESCRIPTOR);
                    String mCUVer = getMCUVer();
                    parcel2.writeNoException();
                    parcel2.writeString(mCUVer);
                    return true;
                case 33:
                    parcel.enforceInterface(DESCRIPTOR);
                    putSettingStr(parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 34:
                    parcel.enforceInterface(DESCRIPTOR);
                    putSettingInt(parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 35:
                    parcel.enforceInterface(DESCRIPTOR);
                    putSettingLong(parcel.readString(), parcel.readLong());
                    parcel2.writeNoException();
                    return true;
                case 36:
                    parcel.enforceInterface(DESCRIPTOR);
                    putSettingFloat(parcel.readString(), parcel.readFloat());
                    parcel2.writeNoException();
                    return true;
                case 37:
                    parcel.enforceInterface(DESCRIPTOR);
                    putSettingBoolean(parcel.readString(), parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 38:
                    parcel.enforceInterface(DESCRIPTOR);
                    commitSetting();
                    parcel2.writeNoException();
                    return true;
                case 39:
                    parcel.enforceInterface(DESCRIPTOR);
                    appySetting();
                    parcel2.writeNoException();
                    return true;
                case 40:
                    parcel.enforceInterface(DESCRIPTOR);
                    boolean settingBoolean = getSettingBoolean(parcel.readString(), parcel.readInt() != 0);
                    parcel2.writeNoException();
                    parcel2.writeInt(settingBoolean ? 1 : 0);
                    return true;
                case 41:
                    parcel.enforceInterface(DESCRIPTOR);
                    float settingFloat = getSettingFloat(parcel.readString(), parcel.readFloat());
                    parcel2.writeNoException();
                    parcel2.writeFloat(settingFloat);
                    return true;
                case 42:
                    parcel.enforceInterface(DESCRIPTOR);
                    int settingInt = getSettingInt(parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(settingInt);
                    return true;
                case 43:
                    parcel.enforceInterface(DESCRIPTOR);
                    long settingLong = getSettingLong(parcel.readString(), parcel.readLong());
                    parcel2.writeNoException();
                    parcel2.writeLong(settingLong);
                    return true;
                case 44:
                    parcel.enforceInterface(DESCRIPTOR);
                    String settingString = getSettingString(parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeString(settingString);
                    return true;
                case 45:
                    parcel.enforceInterface(DESCRIPTOR);
                    sendTouchPos(parcel.readInt(), parcel.readInt(), parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 46:
                    parcel.enforceInterface(DESCRIPTOR);
                    int validMode = getValidMode();
                    parcel2.writeNoException();
                    parcel2.writeInt(validMode);
                    return true;
                case 47:
                    parcel.enforceInterface(DESCRIPTOR);
                    sendBackcarMod();
                    parcel2.writeNoException();
                    return true;
                case 48:
                    parcel.enforceInterface(DESCRIPTOR);
                    sendCanbusData(parcel.createByteArray());
                    parcel2.writeNoException();
                    return true;
                case 49:
                    parcel.enforceInterface(DESCRIPTOR);
                    int i3 = parcel.readInt();
                    int i4 = parcel.readInt();
                    byte[] bArr = i4 >= 0 ? new byte[i4] : null;
                    byte[] airData = getAirData(i3, bArr);
                    parcel2.writeNoException();
                    parcel2.writeByteArray(airData);
                    parcel2.writeByteArray(bArr);
                    return true;
                case 50:
                    parcel.enforceInterface(DESCRIPTOR);
                    sendAudioValue(parcel.createByteArray());
                    parcel2.writeNoException();
                    return true;
                case 51:
                    parcel.enforceInterface(DESCRIPTOR);
                    sendBalFadValue(parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 52:
                    parcel.enforceInterface(DESCRIPTOR);
                    byte[] eqBMTFreValue = getEqBMTFreValue();
                    parcel2.writeNoException();
                    parcel2.writeByteArray(eqBMTFreValue);
                    return true;
                case 53:
                    parcel.enforceInterface(DESCRIPTOR);
                    boolean loudness = getLoudness();
                    parcel2.writeNoException();
                    parcel2.writeInt(loudness ? 1 : 0);
                    return true;
                case 54:
                    parcel.enforceInterface(DESCRIPTOR);
                    int[] bALFADValue = getBALFADValue();
                    parcel2.writeNoException();
                    parcel2.writeIntArray(bALFADValue);
                    return true;
                case 55:
                    parcel.enforceInterface(DESCRIPTOR);
                    int eQMode = getEQMode();
                    parcel2.writeNoException();
                    parcel2.writeInt(eQMode);
                    return true;
                case 56:
                    parcel.enforceInterface(DESCRIPTOR);
                    ICameraService cameraService = getCameraService();
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(cameraService != null ? cameraService.asBinder() : null);
                    return true;
                case 57:
                    parcel.enforceInterface(DESCRIPTOR);
                    sendSndSWVol(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 58:
                    parcel.enforceInterface(DESCRIPTOR);
                    int sndSWVol = getSndSWVol();
                    parcel2.writeNoException();
                    parcel2.writeInt(sndSWVol);
                    return true;
                case 59:
                    parcel.enforceInterface(DESCRIPTOR);
                    notifyModeKeyEvt(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 60:
                    parcel.enforceInterface(DESCRIPTOR);
                    sendBacklight(parcel.readByte(), parcel.readByte());
                    parcel2.writeNoException();
                    return true;
                case 61:
                    parcel.enforceInterface(DESCRIPTOR);
                    sendTVTouchBtnKey(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 62:
                    parcel.enforceInterface(DESCRIPTOR);
                    setValidModeInfor(parcel.readString(), parcel.readString(), parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 63:
                    parcel.enforceInterface(DESCRIPTOR);
                    String validModeTitleInfor = getValidModeTitleInfor();
                    parcel2.writeNoException();
                    parcel2.writeString(validModeTitleInfor);
                    return true;
                case 64:
                    parcel.enforceInterface(DESCRIPTOR);
                    String validModeOtherInfor = getValidModeOtherInfor();
                    parcel2.writeNoException();
                    parcel2.writeString(validModeOtherInfor);
                    return true;
                case 65:
                    parcel.enforceInterface(DESCRIPTOR);
                    boolean validPlayState = getValidPlayState();
                    parcel2.writeNoException();
                    parcel2.writeInt(validPlayState ? 1 : 0);
                    return true;
                case 66:
                    parcel.enforceInterface(DESCRIPTOR);
                    setCamAuxCallback(parcel.readInt(), ICallbackfn.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 67:
                    parcel.enforceInterface(DESCRIPTOR);
                    sendDVRKey(parcel.readByte());
                    parcel2.writeNoException();
                    return true;
                case 68:
                    parcel.enforceInterface(DESCRIPTOR);
                    setSystemBrightness();
                    parcel2.writeNoException();
                    return true;
                case 69:
                    parcel.enforceInterface(DESCRIPTOR);
                    exitCamAuxCallback(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 70:
                    parcel.enforceInterface(DESCRIPTOR);
                    initEventState();
                    parcel2.writeNoException();
                    return true;
                case 71:
                    parcel.enforceInterface(DESCRIPTOR);
                    enterUpgradeMode();
                    parcel2.writeNoException();
                    return true;
                case 72:
                    parcel.enforceInterface(DESCRIPTOR);
                    exitUpgradeMode();
                    parcel2.writeNoException();
                    return true;
                case 73:
                    parcel.enforceInterface(DESCRIPTOR);
                    boolean zSendMcuUpgradeMode = sendMcuUpgradeMode();
                    parcel2.writeNoException();
                    parcel2.writeInt(zSendMcuUpgradeMode ? 1 : 0);
                    return true;
                case 74:
                    parcel.enforceInterface(DESCRIPTOR);
                    boolean zSendMcuUpgradeData = sendMcuUpgradeData(parcel.readLong(), parcel.createByteArray(), parcel.readInt(), parcel.readInt(), parcel.readInt() != 0);
                    parcel2.writeNoException();
                    parcel2.writeInt(zSendMcuUpgradeData ? 1 : 0);
                    return true;
                case 75:
                    parcel.enforceInterface(DESCRIPTOR);
                    boolean zIsUpgradeMode = isUpgradeMode();
                    parcel2.writeNoException();
                    parcel2.writeInt(zIsUpgradeMode ? 1 : 0);
                    return true;
                case 76:
                    parcel.enforceInterface(DESCRIPTOR);
                    sendFactorySet();
                    parcel2.writeNoException();
                    return true;
                case 77:
                    parcel.enforceInterface(DESCRIPTOR);
                    sendVolState(parcel.readInt() != 0, parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 78:
                    parcel.enforceInterface(DESCRIPTOR);
                    changeSetup(parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 79:
                    parcel.enforceInterface(DESCRIPTOR);
                    enterCanUpgradeMode();
                    parcel2.writeNoException();
                    return true;
                case 80:
                    parcel.enforceInterface(DESCRIPTOR);
                    exitCanUpgradeMode();
                    parcel2.writeNoException();
                    return true;
                case 81:
                    parcel.enforceInterface(DESCRIPTOR);
                    boolean zSendCanUpgradeMode = sendCanUpgradeMode();
                    parcel2.writeNoException();
                    parcel2.writeInt(zSendCanUpgradeMode ? 1 : 0);
                    return true;
                case 82:
                    parcel.enforceInterface(DESCRIPTOR);
                    byte bSendCanUpgradeData = sendCanUpgradeData(parcel.createByteArray());
                    parcel2.writeNoException();
                    parcel2.writeByte(bSendCanUpgradeData);
                    return true;
                case 83:
                    parcel.enforceInterface(DESCRIPTOR);
                    boolean zIsCanUpgradeMode = isCanUpgradeMode();
                    parcel2.writeNoException();
                    parcel2.writeInt(zIsCanUpgradeMode ? 1 : 0);
                    return true;
                case 84:
                    parcel.enforceInterface(DESCRIPTOR);
                    byte bWaitCanEnterUpgradeMode = waitCanEnterUpgradeMode();
                    parcel2.writeNoException();
                    parcel2.writeByte(bWaitCanEnterUpgradeMode);
                    return true;
                case 85:
                    parcel.enforceInterface(DESCRIPTOR);
                    sendWheelKey(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 86:
                    parcel.enforceInterface(DESCRIPTOR);
                    setValidModeFullscrState(parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 87:
                    parcel.enforceInterface(DESCRIPTOR);
                    boolean validModeFullscrState = getValidModeFullscrState();
                    parcel2.writeNoException();
                    parcel2.writeInt(validModeFullscrState ? 1 : 0);
                    return true;
                case 88:
                    parcel.enforceInterface(DESCRIPTOR);
                    boolean zIsBackCarConneted = IsBackCarConneted();
                    parcel2.writeNoException();
                    parcel2.writeInt(zIsBackCarConneted ? 1 : 0);
                    return true;
                case 89:
                    parcel.enforceInterface(DESCRIPTOR);
                    int iGetBTStatus = GetBTStatus();
                    parcel2.writeNoException();
                    parcel2.writeInt(iGetBTStatus);
                    return true;
                case 90:
                    parcel.enforceInterface(DESCRIPTOR);
                    setValidModeAllInfor(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 91:
                    parcel.enforceInterface(DESCRIPTOR);
                    String validModeTitleAllInfor = getValidModeTitleAllInfor();
                    parcel2.writeNoException();
                    parcel2.writeString(validModeTitleAllInfor);
                    return true;
                case 92:
                    parcel.enforceInterface(DESCRIPTOR);
                    String validModeAblumAllInfor = getValidModeAblumAllInfor();
                    parcel2.writeNoException();
                    parcel2.writeString(validModeAblumAllInfor);
                    return true;
                case 93:
                    parcel.enforceInterface(DESCRIPTOR);
                    String validModeArtistAllInfor = getValidModeArtistAllInfor();
                    parcel2.writeNoException();
                    parcel2.writeString(validModeArtistAllInfor);
                    return true;
                case 94:
                    parcel.enforceInterface(DESCRIPTOR);
                    int validCurTrack = getValidCurTrack();
                    parcel2.writeNoException();
                    parcel2.writeInt(validCurTrack);
                    return true;
                case 95:
                    parcel.enforceInterface(DESCRIPTOR);
                    int validTotTrack = getValidTotTrack();
                    parcel2.writeNoException();
                    parcel2.writeInt(validTotTrack);
                    return true;
                case 96:
                    parcel.enforceInterface(DESCRIPTOR);
                    int validCurTime = getValidCurTime();
                    parcel2.writeNoException();
                    parcel2.writeInt(validCurTime);
                    return true;
                case 97:
                    parcel.enforceInterface(DESCRIPTOR);
                    int validTotTime = getValidTotTime();
                    parcel2.writeNoException();
                    parcel2.writeInt(validTotTime);
                    return true;
                case 98:
                    parcel.enforceInterface(DESCRIPTOR);
                    int validCurFolder = getValidCurFolder();
                    parcel2.writeNoException();
                    parcel2.writeInt(validCurFolder);
                    return true;
                case 99:
                    parcel.enforceInterface(DESCRIPTOR);
                    int validTotFolder = getValidTotFolder();
                    parcel2.writeNoException();
                    parcel2.writeInt(validTotFolder);
                    return true;
                case 100:
                    parcel.enforceInterface(DESCRIPTOR);
                    int validLoopMode = getValidLoopMode();
                    parcel2.writeNoException();
                    parcel2.writeInt(validLoopMode);
                    return true;
                case 101:
                    parcel.enforceInterface(DESCRIPTOR);
                    int validRepeatMode = getValidRepeatMode();
                    parcel2.writeNoException();
                    parcel2.writeInt(validRepeatMode);
                    return true;
                case 102:
                    parcel.enforceInterface(DESCRIPTOR);
                    int validPlayStatus = getValidPlayStatus();
                    parcel2.writeNoException();
                    parcel2.writeInt(validPlayStatus);
                    return true;
                case 103:
                    parcel.enforceInterface(DESCRIPTOR);
                    byte mainVolval = getMainVolval();
                    parcel2.writeNoException();
                    parcel2.writeByte(mainVolval);
                    return true;
                case 104:
                    parcel.enforceInterface(DESCRIPTOR);
                    boolean zIsMuteOn = IsMuteOn();
                    parcel2.writeNoException();
                    parcel2.writeInt(zIsMuteOn ? 1 : 0);
                    return true;
                case 105:
                    parcel.enforceInterface(DESCRIPTOR);
                    String canVer = getCanVer();
                    parcel2.writeNoException();
                    parcel2.writeString(canVer);
                    return true;
                case 106:
                    parcel.enforceInterface(DESCRIPTOR);
                    SetCanVer(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 107:
                    parcel.enforceInterface(DESCRIPTOR);
                    SetSndFreq(parcel.readByte(), parcel.readByte());
                    parcel2.writeNoException();
                    return true;
                case 108:
                    parcel.enforceInterface(DESCRIPTOR);
                    sendSndFreqArray(parcel.createByteArray());
                    parcel2.writeNoException();
                    return true;
                case 109:
                    parcel.enforceInterface(DESCRIPTOR);
                    int rightSighData = getRightSighData();
                    parcel2.writeNoException();
                    parcel2.writeInt(rightSighData);
                    return true;
                case 110:
                    parcel.enforceInterface(DESCRIPTOR);
                    WriteGammaParm(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 111:
                    parcel.enforceInterface(DESCRIPTOR);
                    int macanSignalState = getMacanSignalState();
                    parcel2.writeNoException();
                    parcel2.writeInt(macanSignalState);
                    return true;
                case 112:
                    parcel.enforceInterface(DESCRIPTOR);
                    SetCanVer2(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 113:
                    parcel.enforceInterface(DESCRIPTOR);
                    int bTMusicStatus = getBTMusicStatus();
                    parcel2.writeNoException();
                    parcel2.writeInt(bTMusicStatus);
                    return true;
                case 114:
                    parcel.enforceInterface(DESCRIPTOR);
                    String validModeAblumInfor = getValidModeAblumInfor();
                    parcel2.writeNoException();
                    parcel2.writeString(validModeAblumInfor);
                    return true;
                case 115:
                    parcel.enforceInterface(DESCRIPTOR);
                    String validModeArtistInfor = getValidModeArtistInfor();
                    parcel2.writeNoException();
                    parcel2.writeString(validModeArtistInfor);
                    return true;
                case 116:
                    parcel.enforceInterface(DESCRIPTOR);
                    sendSystemReset();
                    parcel2.writeNoException();
                    return true;
                case 117:
                    parcel.enforceInterface(DESCRIPTOR);
                    sendResetDVD(parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 118:
                    parcel.enforceInterface(DESCRIPTOR);
                    boolean zIsDiscConneted = IsDiscConneted();
                    parcel2.writeNoException();
                    parcel2.writeInt(zIsDiscConneted ? 1 : 0);
                    return true;
                case 119:
                    parcel.enforceInterface(DESCRIPTOR);
                    boolean zIsBrakeConneted = IsBrakeConneted();
                    parcel2.writeNoException();
                    parcel2.writeInt(zIsBrakeConneted ? 1 : 0);
                    return true;
                case 120:
                    parcel.enforceInterface(DESCRIPTOR);
                    boolean zIsUSBConnected = IsUSBConnected();
                    parcel2.writeNoException();
                    parcel2.writeInt(zIsUSBConnected ? 1 : 0);
                    return true;
                case 121:
                    parcel.enforceInterface(DESCRIPTOR);
                    postRunModeActivity(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 122:
                    parcel.enforceInterface(DESCRIPTOR);
                    setCameraChannel(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 123:
                    parcel.enforceInterface(DESCRIPTOR);
                    openTVout(parcel.readInt(), parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 124:
                    parcel.enforceInterface(DESCRIPTOR);
                    forceCloseTVout(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 125:
                    parcel.enforceInterface(DESCRIPTOR);
                    sendCanbusUpgradeData(parcel.createByteArray());
                    parcel2.writeNoException();
                    return true;
                case 126:
                    parcel.enforceInterface(DESCRIPTOR);
                    responseCanUpgradeMode();
                    parcel2.writeNoException();
                    return true;
                case 127:
                    parcel.enforceInterface(DESCRIPTOR);
                    responseCanUpgradeEvent(parcel.readByte());
                    parcel2.writeNoException();
                    return true;
                case 128:
                    parcel.enforceInterface(DESCRIPTOR);
                    responseCanUpgradeDataEvent(parcel.readByte());
                    parcel2.writeNoException();
                    return true;
                case 129:
                    parcel.enforceInterface(DESCRIPTOR);
                    byte[] gyroData = getGyroData();
                    parcel2.writeNoException();
                    parcel2.writeByteArray(gyroData);
                    return true;
                case 130:
                    parcel.enforceInterface(DESCRIPTOR);
                    boolean zIsHDMIConnected = IsHDMIConnected();
                    parcel2.writeNoException();
                    parcel2.writeInt(zIsHDMIConnected ? 1 : 0);
                    return true;
                case 131:
                    parcel.enforceInterface(DESCRIPTOR);
                    setCanA6DataCallback(ICallbackfn.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 132:
                    parcel.enforceInterface(DESCRIPTOR);
                    setCanA5DataCallback(ICallbackfn.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 133:
                    parcel.enforceInterface(DESCRIPTOR);
                    addMessageListener(ICommunication.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 134:
                    parcel.enforceInterface(DESCRIPTOR);
                    sendMessageToServer(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 135:
                    parcel.enforceInterface(DESCRIPTOR);
                    sendSoftWareReboot();
                    parcel2.writeNoException();
                    return true;
                case 136:
                    parcel.enforceInterface(DESCRIPTOR);
                    String canVer2 = getCanVer2();
                    parcel2.writeNoException();
                    parcel2.writeString(canVer2);
                    return true;
                case 137:
                    parcel.enforceInterface(DESCRIPTOR);
                    boolean radioNoPTYState = getRadioNoPTYState();
                    parcel2.writeNoException();
                    parcel2.writeInt(radioNoPTYState ? 1 : 0);
                    return true;
                case 138:
                    parcel.enforceInterface(DESCRIPTOR);
                    int[] rotateCarPrevX = getRotateCarPrevX();
                    parcel2.writeNoException();
                    parcel2.writeIntArray(rotateCarPrevX);
                    return true;
                case 139:
                    parcel.enforceInterface(DESCRIPTOR);
                    int[] rotateCarPrevY = getRotateCarPrevY();
                    parcel2.writeNoException();
                    parcel2.writeIntArray(rotateCarPrevY);
                    return true;
                case 140:
                    parcel.enforceInterface(DESCRIPTOR);
                    setGyroReset();
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        private static class Proxy implements IEventService {
            public static IEventService sDefaultImpl;
            private IBinder mRemote;

            public String getInterfaceDescriptor() {
                return Stub.DESCRIPTOR;
            }

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void sendMode(int mode, boolean waitAck) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(mode);
                    parcelObtain.writeInt(waitAck ? 1 : 0);
                    if (!this.mRemote.transact(1, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().sendMode(mode, waitAck);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void sendRadioKey(int key) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(key);
                    if (!this.mRemote.transact(2, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().sendRadioKey(key);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void sendTVKey(int key) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(key);
                    if (!this.mRemote.transact(3, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().sendTVKey(key);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void sendSystemKey(int key) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(key);
                    if (!this.mRemote.transact(4, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().sendSystemKey(key);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void sendEQMode(int mode) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(mode);
                    if (!this.mRemote.transact(5, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().sendEQMode(mode);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void sendUserFreq(int freq, boolean fmOrAm) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(freq);
                    parcelObtain.writeInt(fmOrAm ? 1 : 0);
                    if (!this.mRemote.transact(6, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().sendUserFreq(freq, fmOrAm);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void beep() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(7, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().beep();
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void sendMuteState(boolean mute) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(mute ? 1 : 0);
                    if (!this.mRemote.transact(8, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().sendMuteState(mute);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void sendPlayState(boolean play) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(play ? 1 : 0);
                    if (!this.mRemote.transact(9, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().sendPlayState(play);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void sendSetup(byte item, byte val) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeByte(item);
                    parcelObtain.writeByte(val);
                    if (!this.mRemote.transact(10, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().sendSetup(item, val);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void sendBTState(int state) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(state);
                    if (!this.mRemote.transact(11, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().sendBTState(state);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public int getRadioFreq() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(12, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getRadioFreq();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public int[] getRadioFreqList() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(13, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getRadioFreqList();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.createIntArray();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public int getRadioBand() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(14, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getRadioBand();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public int getRadioNum() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(15, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getRadioNum();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public boolean getRadioRDSState() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(16, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getRadioRDSState();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public boolean getRadioPTYState() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(17, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getRadioPTYState();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public int getRadioPTYNum() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(18, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getRadioPTYNum();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public String getRadioPTYName() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(19, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getRadioPTYName();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public boolean getRadioAFState() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(20, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getRadioAFState();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public boolean getRadioTAState() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(21, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getRadioTAState();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public boolean getRadioSTMonoState() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(22, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getRadioSTMonoState();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public boolean getRadioDXLOCState() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(23, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getRadioDXLOCState();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public boolean getRadioAMSState() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(24, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getRadioAMSState();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public boolean getRadioAPSState() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(25, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getRadioAPSState();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public boolean getRadioSteroIconState() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(26, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getRadioSteroIconState();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public boolean getRadioTPIconState() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(27, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getRadioTPIconState();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public boolean getRadioTrafficState() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(28, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getRadioTrafficState();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void setRadioCallback(ICallbackfn cbfnRadio) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(cbfnRadio != null ? cbfnRadio.asBinder() : null);
                    if (!this.mRemote.transact(29, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().setRadioCallback(cbfnRadio);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void setCurModeCallback(int mode, ICallbackfn cbfnCurMode) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(mode);
                    parcelObtain.writeStrongBinder(cbfnCurMode != null ? cbfnCurMode.asBinder() : null);
                    if (!this.mRemote.transact(30, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().setCurModeCallback(mode, cbfnCurMode);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void exitCurMode(int mode) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(mode);
                    if (!this.mRemote.transact(31, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().exitCurMode(mode);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public String getMCUVer() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(32, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getMCUVer();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void putSettingStr(String key, String value) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(key);
                    parcelObtain.writeString(value);
                    if (!this.mRemote.transact(33, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().putSettingStr(key, value);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void putSettingInt(String key, int value) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(key);
                    parcelObtain.writeInt(value);
                    if (!this.mRemote.transact(34, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().putSettingInt(key, value);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void putSettingLong(String key, long value) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(key);
                    parcelObtain.writeLong(value);
                    if (!this.mRemote.transact(35, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().putSettingLong(key, value);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void putSettingFloat(String key, float value) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(key);
                    parcelObtain.writeFloat(value);
                    if (!this.mRemote.transact(36, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().putSettingFloat(key, value);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void putSettingBoolean(String key, boolean value) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(key);
                    parcelObtain.writeInt(value ? 1 : 0);
                    if (!this.mRemote.transact(37, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().putSettingBoolean(key, value);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void commitSetting() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(38, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().commitSetting();
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void appySetting() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(39, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().appySetting();
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public boolean getSettingBoolean(String key, boolean defValue) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(key);
                    parcelObtain.writeInt(defValue ? 1 : 0);
                    if (!this.mRemote.transact(40, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getSettingBoolean(key, defValue);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public float getSettingFloat(String key, float defValue) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(key);
                    parcelObtain.writeFloat(defValue);
                    if (!this.mRemote.transact(41, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getSettingFloat(key, defValue);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readFloat();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public int getSettingInt(String key, int defValue) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(key);
                    parcelObtain.writeInt(defValue);
                    if (!this.mRemote.transact(42, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getSettingInt(key, defValue);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public long getSettingLong(String key, long defValue) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(key);
                    parcelObtain.writeLong(defValue);
                    if (!this.mRemote.transact(43, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getSettingLong(key, defValue);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readLong();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public String getSettingString(String key, String defValue) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(key);
                    parcelObtain.writeString(defValue);
                    if (!this.mRemote.transact(44, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getSettingString(key, defValue);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void sendTouchPos(int x, int y, boolean down) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(x);
                    parcelObtain.writeInt(y);
                    parcelObtain.writeInt(down ? 1 : 0);
                    if (!this.mRemote.transact(45, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().sendTouchPos(x, y, down);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public int getValidMode() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(46, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getValidMode();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void sendBackcarMod() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(47, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().sendBackcarMod();
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void sendCanbusData(byte[] byData) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeByteArray(byData);
                    if (!this.mRemote.transact(48, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().sendCanbusData(byData);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public byte[] getAirData(int dataType, byte[] byData) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(dataType);
                    if (byData == null) {
                        parcelObtain.writeInt(-1);
                    } else {
                        parcelObtain.writeInt(byData.length);
                    }
                    if (!this.mRemote.transact(49, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getAirData(dataType, byData);
                    }
                    parcelObtain2.readException();
                    byte[] bArrCreateByteArray = parcelObtain2.createByteArray();
                    parcelObtain2.readByteArray(byData);
                    return bArrCreateByteArray;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void sendAudioValue(byte[] byData) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeByteArray(byData);
                    if (!this.mRemote.transact(50, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().sendAudioValue(byData);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void sendBalFadValue(int bal, int fad) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(bal);
                    parcelObtain.writeInt(fad);
                    if (!this.mRemote.transact(51, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().sendBalFadValue(bal, fad);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public byte[] getEqBMTFreValue() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(52, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getEqBMTFreValue();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.createByteArray();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public boolean getLoudness() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(53, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getLoudness();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public int[] getBALFADValue() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(54, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getBALFADValue();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.createIntArray();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public int getEQMode() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(55, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getEQMode();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public ICameraService getCameraService() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(56, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getCameraService();
                    }
                    parcelObtain2.readException();
                    return ICameraService.Stub.asInterface(parcelObtain2.readStrongBinder());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void sendSndSWVol(int vol) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(vol);
                    if (!this.mRemote.transact(57, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().sendSndSWVol(vol);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public int getSndSWVol() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(58, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getSndSWVol();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void notifyModeKeyEvt(int key) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(key);
                    if (!this.mRemote.transact(59, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().notifyModeKeyEvt(key);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void sendBacklight(byte dayLight, byte nightLight) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeByte(dayLight);
                    parcelObtain.writeByte(nightLight);
                    if (!this.mRemote.transact(60, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().sendBacklight(dayLight, nightLight);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void sendTVTouchBtnKey(int key) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(key);
                    if (!this.mRemote.transact(61, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().sendTVTouchBtnKey(key);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void setValidModeInfor(String titleInfor, String otherInfor, boolean playState) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(titleInfor);
                    parcelObtain.writeString(otherInfor);
                    parcelObtain.writeInt(playState ? 1 : 0);
                    if (!this.mRemote.transact(62, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().setValidModeInfor(titleInfor, otherInfor, playState);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public String getValidModeTitleInfor() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(63, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getValidModeTitleInfor();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public String getValidModeOtherInfor() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(64, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getValidModeOtherInfor();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public boolean getValidPlayState() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(65, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getValidPlayState();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void setCamAuxCallback(int camAuxmode, ICallbackfn cbfnCameraAux) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(camAuxmode);
                    parcelObtain.writeStrongBinder(cbfnCameraAux != null ? cbfnCameraAux.asBinder() : null);
                    if (!this.mRemote.transact(66, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().setCamAuxCallback(camAuxmode, cbfnCameraAux);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void sendDVRKey(byte key) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeByte(key);
                    if (!this.mRemote.transact(67, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().sendDVRKey(key);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void setSystemBrightness() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(68, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().setSystemBrightness();
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void exitCamAuxCallback(int camAuxmode) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(camAuxmode);
                    if (!this.mRemote.transact(69, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().exitCamAuxCallback(camAuxmode);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void initEventState() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(70, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().initEventState();
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void enterUpgradeMode() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(71, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().enterUpgradeMode();
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void exitUpgradeMode() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(72, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().exitUpgradeMode();
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public boolean sendMcuUpgradeMode() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(73, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().sendMcuUpgradeMode();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public boolean sendMcuUpgradeData(long dataStartAddr, byte[] bydata, int startPos, int len, boolean lastFrame) throws Throwable {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeLong(dataStartAddr);
                    parcelObtain.writeByteArray(bydata);
                    parcelObtain.writeInt(startPos);
                    parcelObtain.writeInt(len);
                    parcelObtain.writeInt(lastFrame ? 1 : 0);
                    try {
                        if (!this.mRemote.transact(74, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                            boolean zSendMcuUpgradeData = Stub.getDefaultImpl().sendMcuUpgradeData(dataStartAddr, bydata, startPos, len, lastFrame);
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                            return zSendMcuUpgradeData;
                        }
                        parcelObtain2.readException();
                        boolean z = parcelObtain2.readInt() != 0;
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        return z;
                    } catch (Throwable th) {
                        th = th;
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public boolean isUpgradeMode() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(75, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().isUpgradeMode();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void sendFactorySet() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(76, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().sendFactorySet();
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void sendVolState(boolean bMuteState, int Vol) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(bMuteState ? 1 : 0);
                    parcelObtain.writeInt(Vol);
                    if (!this.mRemote.transact(77, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().sendVolState(bMuteState, Vol);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void changeSetup(String key, String value) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(key);
                    parcelObtain.writeString(value);
                    if (!this.mRemote.transact(78, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().changeSetup(key, value);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void enterCanUpgradeMode() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(79, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().enterCanUpgradeMode();
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void exitCanUpgradeMode() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(80, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().exitCanUpgradeMode();
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public boolean sendCanUpgradeMode() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(81, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().sendCanUpgradeMode();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public byte sendCanUpgradeData(byte[] data) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeByteArray(data);
                    if (!this.mRemote.transact(82, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().sendCanUpgradeData(data);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readByte();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public boolean isCanUpgradeMode() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(83, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().isCanUpgradeMode();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public byte waitCanEnterUpgradeMode() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(84, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().waitCanEnterUpgradeMode();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readByte();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void sendWheelKey(int key) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(key);
                    if (!this.mRemote.transact(85, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().sendWheelKey(key);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void setValidModeFullscrState(boolean state) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(state ? 1 : 0);
                    if (!this.mRemote.transact(86, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().setValidModeFullscrState(state);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public boolean getValidModeFullscrState() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(87, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getValidModeFullscrState();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public boolean IsBackCarConneted() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(88, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().IsBackCarConneted();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public int GetBTStatus() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(89, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().GetBTStatus();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void setValidModeAllInfor(String titleInfor, String abluminfor, String artistinfor, int iCurTrack, int iTotTrack, int iCurFolder, int iTotFolder, int iCurTime, int iTotTime, int iLoopMode, int iRepeatMode, int iPlayStatus) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(titleInfor);
                    parcelObtain.writeString(abluminfor);
                    parcelObtain.writeString(artistinfor);
                    parcelObtain.writeInt(iCurTrack);
                    parcelObtain.writeInt(iTotTrack);
                    parcelObtain.writeInt(iCurFolder);
                    parcelObtain.writeInt(iTotFolder);
                    parcelObtain.writeInt(iCurTime);
                    parcelObtain.writeInt(iTotTime);
                    parcelObtain.writeInt(iLoopMode);
                    parcelObtain.writeInt(iRepeatMode);
                    parcelObtain.writeInt(iPlayStatus);
                    if (!this.mRemote.transact(90, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().setValidModeAllInfor(titleInfor, abluminfor, artistinfor, iCurTrack, iTotTrack, iCurFolder, iTotFolder, iCurTime, iTotTime, iLoopMode, iRepeatMode, iPlayStatus);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public String getValidModeTitleAllInfor() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(91, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getValidModeTitleAllInfor();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public String getValidModeAblumAllInfor() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(92, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getValidModeAblumAllInfor();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public String getValidModeArtistAllInfor() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(93, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getValidModeArtistAllInfor();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public int getValidCurTrack() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(94, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getValidCurTrack();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public int getValidTotTrack() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(95, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getValidTotTrack();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public int getValidCurTime() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(96, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getValidCurTime();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public int getValidTotTime() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(97, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getValidTotTime();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public int getValidCurFolder() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(98, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getValidCurFolder();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public int getValidTotFolder() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(99, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getValidTotFolder();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public int getValidLoopMode() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(100, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getValidLoopMode();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public int getValidRepeatMode() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(101, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getValidRepeatMode();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public int getValidPlayStatus() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(102, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getValidPlayStatus();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public byte getMainVolval() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(103, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getMainVolval();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readByte();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public boolean IsMuteOn() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(104, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().IsMuteOn();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public String getCanVer() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(105, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getCanVer();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void SetCanVer(String VerInfor) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(VerInfor);
                    if (!this.mRemote.transact(106, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().SetCanVer(VerInfor);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void SetSndFreq(byte byFreqItem, byte byItemVal) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeByte(byFreqItem);
                    parcelObtain.writeByte(byItemVal);
                    if (!this.mRemote.transact(107, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().SetSndFreq(byFreqItem, byItemVal);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void sendSndFreqArray(byte[] byData) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeByteArray(byData);
                    if (!this.mRemote.transact(108, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().sendSndFreqArray(byData);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public int getRightSighData() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(109, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getRightSighData();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void WriteGammaParm(int iParm) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(iParm);
                    if (!this.mRemote.transact(110, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().WriteGammaParm(iParm);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public int getMacanSignalState() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(111, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getMacanSignalState();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void SetCanVer2(String VerInfor) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(VerInfor);
                    if (!this.mRemote.transact(112, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().SetCanVer2(VerInfor);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public int getBTMusicStatus() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(113, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getBTMusicStatus();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public String getValidModeAblumInfor() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(114, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getValidModeAblumInfor();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public String getValidModeArtistInfor() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(115, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getValidModeArtistInfor();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void sendSystemReset() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(116, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().sendSystemReset();
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void sendResetDVD(boolean bReset) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(bReset ? 1 : 0);
                    if (!this.mRemote.transact(117, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().sendResetDVD(bReset);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public boolean IsDiscConneted() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(118, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().IsDiscConneted();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public boolean IsBrakeConneted() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(119, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().IsBrakeConneted();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public boolean IsUSBConnected() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(120, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().IsUSBConnected();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void postRunModeActivity(int mode) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(mode);
                    if (!this.mRemote.transact(121, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().postRunModeActivity(mode);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void setCameraChannel(String channel) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(channel);
                    if (!this.mRemote.transact(122, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().setCameraChannel(channel);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void openTVout(int controller, boolean open) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(controller);
                    parcelObtain.writeInt(open ? 1 : 0);
                    if (!this.mRemote.transact(123, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().openTVout(controller, open);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void forceCloseTVout(int controller) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(controller);
                    if (!this.mRemote.transact(124, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().forceCloseTVout(controller);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void sendCanbusUpgradeData(byte[] byData) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeByteArray(byData);
                    if (!this.mRemote.transact(125, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().sendCanbusUpgradeData(byData);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void responseCanUpgradeMode() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(126, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().responseCanUpgradeMode();
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void responseCanUpgradeEvent(byte byData) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeByte(byData);
                    if (!this.mRemote.transact(127, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().responseCanUpgradeEvent(byData);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void responseCanUpgradeDataEvent(byte byData) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeByte(byData);
                    if (!this.mRemote.transact(128, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().responseCanUpgradeDataEvent(byData);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public byte[] getGyroData() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(129, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getGyroData();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.createByteArray();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public boolean IsHDMIConnected() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(130, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().IsHDMIConnected();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void setCanA6DataCallback(ICallbackfn cbfnCan) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(cbfnCan != null ? cbfnCan.asBinder() : null);
                    if (!this.mRemote.transact(131, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().setCanA6DataCallback(cbfnCan);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void setCanA5DataCallback(ICallbackfn cbfnCan) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(cbfnCan != null ? cbfnCan.asBinder() : null);
                    if (!this.mRemote.transact(132, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().setCanA5DataCallback(cbfnCan);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void addMessageListener(ICommunication comm) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(comm != null ? comm.asBinder() : null);
                    if (!this.mRemote.transact(133, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().addMessageListener(comm);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void sendMessageToServer(String msg) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(msg);
                    if (!this.mRemote.transact(134, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().sendMessageToServer(msg);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void sendSoftWareReboot() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(135, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().sendSoftWareReboot();
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public String getCanVer2() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(136, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getCanVer2();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public boolean getRadioNoPTYState() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(137, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getRadioNoPTYState();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public int[] getRotateCarPrevX() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(138, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getRotateCarPrevX();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.createIntArray();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public int[] getRotateCarPrevY() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(139, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getRotateCarPrevY();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.createIntArray();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void setGyroReset() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(140, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().setGyroReset();
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public static boolean setDefaultImpl(IEventService impl) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (impl == null) {
                return false;
            }
            Proxy.sDefaultImpl = impl;
            return true;
        }

        public static IEventService getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }
    }
}
