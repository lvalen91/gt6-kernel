package com.szchoiceway.eventcenter;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.Surface;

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
        public void SetCanVer(String str) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void SetCanVer2(String str) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void SetSndFreq(byte b, byte b2) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void WriteGammaParm(int i) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void addMessageListener(ICommunication iCommunication) throws RemoteException {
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
        public void changeSetup(String str, String str2) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void closeCamera(int i, int i2) throws RemoteException {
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
        public void exitCamAuxCallback(int i) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void exitCanUpgradeMode() throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void exitCurMode(int i) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void exitUpgradeMode() throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void forceCloseTVout(int i) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public byte[] getAirData(int i, byte[] bArr) throws RemoteException {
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
        public int getFrameCount(int i) throws RemoteException {
            return 0;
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
        public int getOpenCameraStatusChanged(int i) throws RemoteException {
            return 0;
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
        public boolean getSettingBoolean(String str, boolean z) throws RemoteException {
            return false;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public float getSettingFloat(String str, float f) throws RemoteException {
            return 0.0f;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public int getSettingInt(String str, int i) throws RemoteException {
            return 0;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public long getSettingLong(String str, long j) throws RemoteException {
            return 0L;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public String getSettingString(String str, String str2) throws RemoteException {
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
        public int getVirtualDisplayId() throws RemoteException {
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
        public void notifyModeKeyEvt(int i) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void openCamera(Surface surface, int i, int i2, int i3) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void openTVout(int i, boolean z) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void postRunModeActivity(int i) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void putSettingBoolean(String str, boolean z) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void putSettingFloat(String str, float f) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void putSettingInt(String str, int i) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void putSettingLong(String str, long j) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void putSettingStr(String str, String str2) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void responseCanUpgradeDataEvent(byte b) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void responseCanUpgradeEvent(byte b) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void responseCanUpgradeMode() throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void sendAudioValue(byte[] bArr) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void sendBTState(int i) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void sendBackcarMod() throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void sendBacklight(byte b, byte b2) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void sendBalFadValue(int i, int i2) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public byte sendCanUpgradeData(byte[] bArr) throws RemoteException {
            return (byte) 0;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public boolean sendCanUpgradeMode() throws RemoteException {
            return false;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void sendCanbusData(byte[] bArr) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void sendCanbusUpgradeData(byte[] bArr) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void sendDVRKey(byte b) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void sendEQMode(int i) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void sendFactorySet() throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public boolean sendMcuUpgradeData(long j, byte[] bArr, int i, int i2, boolean z) throws RemoteException {
            return false;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public boolean sendMcuUpgradeMode() throws RemoteException {
            return false;
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void sendMessageToServer(String str) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void sendMode(int i, boolean z) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void sendMuteState(boolean z) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void sendPlayState(boolean z) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void sendRadioKey(int i) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void sendResetDVD(boolean z) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void sendSetup(byte b, byte b2) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void sendSndFreqArray(byte[] bArr) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void sendSndSWVol(int i) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void sendSoftWareReboot() throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void sendSystemKey(int i) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void sendSystemReset() throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void sendTVKey(int i) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void sendTVTouchBtnKey(int i) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void sendTouchPos(int i, int i2, boolean z) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void sendUserFreq(int i, boolean z) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void sendVolState(boolean z, int i) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void sendWheelKey(int i) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void setCamAuxCallback(int i, ICallbackfn iCallbackfn) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void setCameraChannel(String str) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void setCanA5DataCallback(ICallbackfn iCallbackfn) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void setCanA6DataCallback(ICallbackfn iCallbackfn) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void setCurModeCallback(int i, ICallbackfn iCallbackfn) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void setDashBoardCallback(ICallbackfn iCallbackfn) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void setGyroReset() throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void setRadioCallback(ICallbackfn iCallbackfn) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void setSystemBrightness() throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void setUpgradeCallback(ICallbackfn iCallbackfn) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void setValidModeAllInfor(String str, String str2, String str3, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void setValidModeFullscrState(boolean z) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public void setValidModeInfor(String str, String str2, boolean z) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.IEventService
        public int setVirtualDisplaySurface(Surface surface, int i, int i2) throws RemoteException {
            return 0;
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

    void SetCanVer(String str) throws RemoteException;

    void SetCanVer2(String str) throws RemoteException;

    void SetSndFreq(byte b, byte b2) throws RemoteException;

    void WriteGammaParm(int i) throws RemoteException;

    void addMessageListener(ICommunication iCommunication) throws RemoteException;

    void appySetting() throws RemoteException;

    void beep() throws RemoteException;

    void changeSetup(String str, String str2) throws RemoteException;

    void closeCamera(int i, int i2) throws RemoteException;

    void commitSetting() throws RemoteException;

    void enterCanUpgradeMode() throws RemoteException;

    void enterUpgradeMode() throws RemoteException;

    void exitCamAuxCallback(int i) throws RemoteException;

    void exitCanUpgradeMode() throws RemoteException;

    void exitCurMode(int i) throws RemoteException;

    void exitUpgradeMode() throws RemoteException;

    void forceCloseTVout(int i) throws RemoteException;

    byte[] getAirData(int i, byte[] bArr) throws RemoteException;

    int[] getBALFADValue() throws RemoteException;

    int getBTMusicStatus() throws RemoteException;

    ICameraService getCameraService() throws RemoteException;

    String getCanVer() throws RemoteException;

    String getCanVer2() throws RemoteException;

    int getEQMode() throws RemoteException;

    byte[] getEqBMTFreValue() throws RemoteException;

    int getFrameCount(int i) throws RemoteException;

    byte[] getGyroData() throws RemoteException;

    boolean getLoudness() throws RemoteException;

    String getMCUVer() throws RemoteException;

    int getMacanSignalState() throws RemoteException;

    byte getMainVolval() throws RemoteException;

    int getOpenCameraStatusChanged(int i) throws RemoteException;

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

    boolean getSettingBoolean(String str, boolean z) throws RemoteException;

    float getSettingFloat(String str, float f) throws RemoteException;

    int getSettingInt(String str, int i) throws RemoteException;

    long getSettingLong(String str, long j) throws RemoteException;

    String getSettingString(String str, String str2) throws RemoteException;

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

    int getVirtualDisplayId() throws RemoteException;

    void initEventState() throws RemoteException;

    boolean isCanUpgradeMode() throws RemoteException;

    boolean isUpgradeMode() throws RemoteException;

    void notifyModeKeyEvt(int i) throws RemoteException;

    void openCamera(Surface surface, int i, int i2, int i3) throws RemoteException;

    void openTVout(int i, boolean z) throws RemoteException;

    void postRunModeActivity(int i) throws RemoteException;

    void putSettingBoolean(String str, boolean z) throws RemoteException;

    void putSettingFloat(String str, float f) throws RemoteException;

    void putSettingInt(String str, int i) throws RemoteException;

    void putSettingLong(String str, long j) throws RemoteException;

    void putSettingStr(String str, String str2) throws RemoteException;

    void responseCanUpgradeDataEvent(byte b) throws RemoteException;

    void responseCanUpgradeEvent(byte b) throws RemoteException;

    void responseCanUpgradeMode() throws RemoteException;

    void sendAudioValue(byte[] bArr) throws RemoteException;

    void sendBTState(int i) throws RemoteException;

    void sendBackcarMod() throws RemoteException;

    void sendBacklight(byte b, byte b2) throws RemoteException;

    void sendBalFadValue(int i, int i2) throws RemoteException;

    byte sendCanUpgradeData(byte[] bArr) throws RemoteException;

    boolean sendCanUpgradeMode() throws RemoteException;

    void sendCanbusData(byte[] bArr) throws RemoteException;

    void sendCanbusUpgradeData(byte[] bArr) throws RemoteException;

    void sendDVRKey(byte b) throws RemoteException;

    void sendEQMode(int i) throws RemoteException;

    void sendFactorySet() throws RemoteException;

    boolean sendMcuUpgradeData(long j, byte[] bArr, int i, int i2, boolean z) throws RemoteException;

    boolean sendMcuUpgradeMode() throws RemoteException;

    void sendMessageToServer(String str) throws RemoteException;

    void sendMode(int i, boolean z) throws RemoteException;

    void sendMuteState(boolean z) throws RemoteException;

    void sendPlayState(boolean z) throws RemoteException;

    void sendRadioKey(int i) throws RemoteException;

    void sendResetDVD(boolean z) throws RemoteException;

    void sendSetup(byte b, byte b2) throws RemoteException;

    void sendSndFreqArray(byte[] bArr) throws RemoteException;

    void sendSndSWVol(int i) throws RemoteException;

    void sendSoftWareReboot() throws RemoteException;

    void sendSystemKey(int i) throws RemoteException;

    void sendSystemReset() throws RemoteException;

    void sendTVKey(int i) throws RemoteException;

    void sendTVTouchBtnKey(int i) throws RemoteException;

    void sendTouchPos(int i, int i2, boolean z) throws RemoteException;

    void sendUserFreq(int i, boolean z) throws RemoteException;

    void sendVolState(boolean z, int i) throws RemoteException;

    void sendWheelKey(int i) throws RemoteException;

    void setCamAuxCallback(int i, ICallbackfn iCallbackfn) throws RemoteException;

    void setCameraChannel(String str) throws RemoteException;

    void setCanA5DataCallback(ICallbackfn iCallbackfn) throws RemoteException;

    void setCanA6DataCallback(ICallbackfn iCallbackfn) throws RemoteException;

    void setCurModeCallback(int i, ICallbackfn iCallbackfn) throws RemoteException;

    void setDashBoardCallback(ICallbackfn iCallbackfn) throws RemoteException;

    void setGyroReset() throws RemoteException;

    void setRadioCallback(ICallbackfn iCallbackfn) throws RemoteException;

    void setSystemBrightness() throws RemoteException;

    void setUpgradeCallback(ICallbackfn iCallbackfn) throws RemoteException;

    void setValidModeAllInfor(String str, String str2, String str3, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) throws RemoteException;

    void setValidModeFullscrState(boolean z) throws RemoteException;

    void setValidModeInfor(String str, String str2, boolean z) throws RemoteException;

    int setVirtualDisplaySurface(Surface surface, int i, int i2) throws RemoteException;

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
        static final int TRANSACTION_closeCamera = 146;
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
        static final int TRANSACTION_getFrameCount = 147;
        static final int TRANSACTION_getGyroData = 129;
        static final int TRANSACTION_getLoudness = 53;
        static final int TRANSACTION_getMCUVer = 32;
        static final int TRANSACTION_getMacanSignalState = 111;
        static final int TRANSACTION_getMainVolval = 103;
        static final int TRANSACTION_getOpenCameraStatusChanged = 148;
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
        static final int TRANSACTION_getVirtualDisplayId = 142;
        static final int TRANSACTION_initEventState = 70;
        static final int TRANSACTION_isCanUpgradeMode = 83;
        static final int TRANSACTION_isUpgradeMode = 75;
        static final int TRANSACTION_notifyModeKeyEvt = 59;
        static final int TRANSACTION_openCamera = 145;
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
        static final int TRANSACTION_setDashBoardCallback = 143;
        static final int TRANSACTION_setGyroReset = 140;
        static final int TRANSACTION_setRadioCallback = 29;
        static final int TRANSACTION_setSystemBrightness = 68;
        static final int TRANSACTION_setUpgradeCallback = 144;
        static final int TRANSACTION_setValidModeAllInfor = 90;
        static final int TRANSACTION_setValidModeFullscrState = 86;
        static final int TRANSACTION_setValidModeInfor = 62;
        static final int TRANSACTION_setVirtualDisplaySurface = 141;
        static final int TRANSACTION_waitCanEnterUpgradeMode = 84;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static IEventService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IEventService)) {
                return (IEventService) iInterfaceQueryLocalInterface;
            }
            return new Proxy(iBinder);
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
                case 141:
                    parcel.enforceInterface(DESCRIPTOR);
                    int virtualDisplaySurface = setVirtualDisplaySurface(parcel.readInt() != 0 ? (Surface) Surface.CREATOR.createFromParcel(parcel) : null, parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(virtualDisplaySurface);
                    return true;
                case 142:
                    parcel.enforceInterface(DESCRIPTOR);
                    int virtualDisplayId = getVirtualDisplayId();
                    parcel2.writeNoException();
                    parcel2.writeInt(virtualDisplayId);
                    return true;
                case 143:
                    parcel.enforceInterface(DESCRIPTOR);
                    setDashBoardCallback(ICallbackfn.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 144:
                    parcel.enforceInterface(DESCRIPTOR);
                    setUpgradeCallback(ICallbackfn.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 145:
                    parcel.enforceInterface(DESCRIPTOR);
                    openCamera(parcel.readInt() != 0 ? (Surface) Surface.CREATOR.createFromParcel(parcel) : null, parcel.readInt(), parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 146:
                    parcel.enforceInterface(DESCRIPTOR);
                    closeCamera(parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 147:
                    parcel.enforceInterface(DESCRIPTOR);
                    int frameCount = getFrameCount(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(frameCount);
                    return true;
                case 148:
                    parcel.enforceInterface(DESCRIPTOR);
                    int openCameraStatusChanged = getOpenCameraStatusChanged(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(openCameraStatusChanged);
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

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void sendMode(int i, boolean z) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(z ? 1 : 0);
                    if (!this.mRemote.transact(1, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().sendMode(i, z);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void sendRadioKey(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    if (!this.mRemote.transact(2, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().sendRadioKey(i);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void sendTVKey(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    if (!this.mRemote.transact(3, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().sendTVKey(i);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void sendSystemKey(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    if (!this.mRemote.transact(4, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().sendSystemKey(i);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void sendEQMode(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    if (!this.mRemote.transact(5, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().sendEQMode(i);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void sendUserFreq(int i, boolean z) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(z ? 1 : 0);
                    if (!this.mRemote.transact(6, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().sendUserFreq(i, z);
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
            public void sendMuteState(boolean z) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(z ? 1 : 0);
                    if (!this.mRemote.transact(8, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().sendMuteState(z);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void sendPlayState(boolean z) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(z ? 1 : 0);
                    if (!this.mRemote.transact(9, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().sendPlayState(z);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void sendSetup(byte b, byte b2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeByte(b);
                    parcelObtain.writeByte(b2);
                    if (!this.mRemote.transact(10, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().sendSetup(b, b2);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void sendBTState(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    if (!this.mRemote.transact(11, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().sendBTState(i);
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
            public void setRadioCallback(ICallbackfn iCallbackfn) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iCallbackfn != null ? iCallbackfn.asBinder() : null);
                    if (!this.mRemote.transact(29, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().setRadioCallback(iCallbackfn);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void setCurModeCallback(int i, ICallbackfn iCallbackfn) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeStrongBinder(iCallbackfn != null ? iCallbackfn.asBinder() : null);
                    if (!this.mRemote.transact(30, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().setCurModeCallback(i, iCallbackfn);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void exitCurMode(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    if (!this.mRemote.transact(31, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().exitCurMode(i);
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
            public void putSettingStr(String str, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    if (!this.mRemote.transact(33, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().putSettingStr(str, str2);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void putSettingInt(String str, int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i);
                    if (!this.mRemote.transact(34, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().putSettingInt(str, i);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void putSettingLong(String str, long j) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeLong(j);
                    if (!this.mRemote.transact(35, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().putSettingLong(str, j);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void putSettingFloat(String str, float f) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeFloat(f);
                    if (!this.mRemote.transact(36, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().putSettingFloat(str, f);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void putSettingBoolean(String str, boolean z) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(z ? 1 : 0);
                    if (!this.mRemote.transact(37, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().putSettingBoolean(str, z);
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
            public boolean getSettingBoolean(String str, boolean z) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(z ? 1 : 0);
                    if (!this.mRemote.transact(40, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getSettingBoolean(str, z);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public float getSettingFloat(String str, float f) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeFloat(f);
                    if (!this.mRemote.transact(41, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getSettingFloat(str, f);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readFloat();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public int getSettingInt(String str, int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i);
                    if (!this.mRemote.transact(42, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getSettingInt(str, i);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public long getSettingLong(String str, long j) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeLong(j);
                    if (!this.mRemote.transact(43, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getSettingLong(str, j);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readLong();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public String getSettingString(String str, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    if (!this.mRemote.transact(44, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getSettingString(str, str2);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void sendTouchPos(int i, int i2, boolean z) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeInt(z ? 1 : 0);
                    if (!this.mRemote.transact(45, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().sendTouchPos(i, i2, z);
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
            public void sendCanbusData(byte[] bArr) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeByteArray(bArr);
                    if (!this.mRemote.transact(48, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().sendCanbusData(bArr);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public byte[] getAirData(int i, byte[] bArr) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    if (bArr == null) {
                        parcelObtain.writeInt(-1);
                    } else {
                        parcelObtain.writeInt(bArr.length);
                    }
                    if (!this.mRemote.transact(49, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getAirData(i, bArr);
                    }
                    parcelObtain2.readException();
                    byte[] bArrCreateByteArray = parcelObtain2.createByteArray();
                    parcelObtain2.readByteArray(bArr);
                    return bArrCreateByteArray;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void sendAudioValue(byte[] bArr) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeByteArray(bArr);
                    if (!this.mRemote.transact(50, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().sendAudioValue(bArr);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void sendBalFadValue(int i, int i2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    if (!this.mRemote.transact(51, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().sendBalFadValue(i, i2);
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
            public void sendSndSWVol(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    if (!this.mRemote.transact(57, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().sendSndSWVol(i);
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
            public void notifyModeKeyEvt(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    if (!this.mRemote.transact(59, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().notifyModeKeyEvt(i);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void sendBacklight(byte b, byte b2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeByte(b);
                    parcelObtain.writeByte(b2);
                    if (!this.mRemote.transact(60, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().sendBacklight(b, b2);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void sendTVTouchBtnKey(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    if (!this.mRemote.transact(61, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().sendTVTouchBtnKey(i);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void setValidModeInfor(String str, String str2, boolean z) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeInt(z ? 1 : 0);
                    if (!this.mRemote.transact(62, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().setValidModeInfor(str, str2, z);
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
            public void setCamAuxCallback(int i, ICallbackfn iCallbackfn) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeStrongBinder(iCallbackfn != null ? iCallbackfn.asBinder() : null);
                    if (!this.mRemote.transact(66, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().setCamAuxCallback(i, iCallbackfn);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void sendDVRKey(byte b) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeByte(b);
                    if (!this.mRemote.transact(67, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().sendDVRKey(b);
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
            public void exitCamAuxCallback(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    if (!this.mRemote.transact(69, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().exitCamAuxCallback(i);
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
            public boolean sendMcuUpgradeData(long j, byte[] bArr, int i, int i2, boolean z) throws Throwable {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeByteArray(bArr);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeInt(z ? 1 : 0);
                    try {
                        if (!this.mRemote.transact(74, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                            boolean zSendMcuUpgradeData = Stub.getDefaultImpl().sendMcuUpgradeData(j, bArr, i, i2, z);
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                            return zSendMcuUpgradeData;
                        }
                        parcelObtain2.readException();
                        boolean z2 = parcelObtain2.readInt() != 0;
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        return z2;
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
            public void sendVolState(boolean z, int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(z ? 1 : 0);
                    parcelObtain.writeInt(i);
                    if (!this.mRemote.transact(77, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().sendVolState(z, i);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void changeSetup(String str, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    if (!this.mRemote.transact(78, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().changeSetup(str, str2);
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
            public byte sendCanUpgradeData(byte[] bArr) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeByteArray(bArr);
                    if (!this.mRemote.transact(82, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().sendCanUpgradeData(bArr);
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
            public void sendWheelKey(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    if (!this.mRemote.transact(85, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().sendWheelKey(i);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void setValidModeFullscrState(boolean z) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(z ? 1 : 0);
                    if (!this.mRemote.transact(86, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().setValidModeFullscrState(z);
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
            public void setValidModeAllInfor(String str, String str2, String str3, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeInt(i3);
                    parcelObtain.writeInt(i4);
                    parcelObtain.writeInt(i5);
                    parcelObtain.writeInt(i6);
                    parcelObtain.writeInt(i7);
                    parcelObtain.writeInt(i8);
                    parcelObtain.writeInt(i9);
                    if (!this.mRemote.transact(90, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().setValidModeAllInfor(str, str2, str3, i, i2, i3, i4, i5, i6, i7, i8, i9);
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
            public void SetCanVer(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    if (!this.mRemote.transact(106, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().SetCanVer(str);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void SetSndFreq(byte b, byte b2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeByte(b);
                    parcelObtain.writeByte(b2);
                    if (!this.mRemote.transact(107, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().SetSndFreq(b, b2);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void sendSndFreqArray(byte[] bArr) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeByteArray(bArr);
                    if (!this.mRemote.transact(108, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().sendSndFreqArray(bArr);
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
            public void WriteGammaParm(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    if (!this.mRemote.transact(110, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().WriteGammaParm(i);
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
            public void SetCanVer2(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    if (!this.mRemote.transact(112, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().SetCanVer2(str);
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
            public void sendResetDVD(boolean z) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(z ? 1 : 0);
                    if (!this.mRemote.transact(117, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().sendResetDVD(z);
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
            public void postRunModeActivity(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    if (!this.mRemote.transact(121, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().postRunModeActivity(i);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void setCameraChannel(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    if (!this.mRemote.transact(122, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().setCameraChannel(str);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void openTVout(int i, boolean z) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(z ? 1 : 0);
                    if (!this.mRemote.transact(123, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().openTVout(i, z);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void forceCloseTVout(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    if (!this.mRemote.transact(124, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().forceCloseTVout(i);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void sendCanbusUpgradeData(byte[] bArr) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeByteArray(bArr);
                    if (!this.mRemote.transact(125, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().sendCanbusUpgradeData(bArr);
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
            public void responseCanUpgradeEvent(byte b) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeByte(b);
                    if (!this.mRemote.transact(127, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().responseCanUpgradeEvent(b);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void responseCanUpgradeDataEvent(byte b) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeByte(b);
                    if (!this.mRemote.transact(128, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().responseCanUpgradeDataEvent(b);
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
            public void setCanA6DataCallback(ICallbackfn iCallbackfn) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iCallbackfn != null ? iCallbackfn.asBinder() : null);
                    if (!this.mRemote.transact(131, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().setCanA6DataCallback(iCallbackfn);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void setCanA5DataCallback(ICallbackfn iCallbackfn) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iCallbackfn != null ? iCallbackfn.asBinder() : null);
                    if (!this.mRemote.transact(132, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().setCanA5DataCallback(iCallbackfn);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void addMessageListener(ICommunication iCommunication) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iCommunication != null ? iCommunication.asBinder() : null);
                    if (!this.mRemote.transact(133, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().addMessageListener(iCommunication);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void sendMessageToServer(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    if (!this.mRemote.transact(134, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().sendMessageToServer(str);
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

            @Override // com.szchoiceway.eventcenter.IEventService
            public int setVirtualDisplaySurface(Surface surface, int i, int i2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (surface != null) {
                        parcelObtain.writeInt(1);
                        surface.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    if (!this.mRemote.transact(141, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().setVirtualDisplaySurface(surface, i, i2);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public int getVirtualDisplayId() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(142, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getVirtualDisplayId();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void setDashBoardCallback(ICallbackfn iCallbackfn) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iCallbackfn != null ? iCallbackfn.asBinder() : null);
                    if (!this.mRemote.transact(143, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().setDashBoardCallback(iCallbackfn);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void setUpgradeCallback(ICallbackfn iCallbackfn) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iCallbackfn != null ? iCallbackfn.asBinder() : null);
                    if (!this.mRemote.transact(144, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().setUpgradeCallback(iCallbackfn);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void openCamera(Surface surface, int i, int i2, int i3) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (surface != null) {
                        parcelObtain.writeInt(1);
                        surface.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeInt(i3);
                    if (!this.mRemote.transact(145, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().openCamera(surface, i, i2, i3);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public void closeCamera(int i, int i2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    if (!this.mRemote.transact(146, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().closeCamera(i, i2);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public int getFrameCount(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    if (!this.mRemote.transact(147, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getFrameCount(i);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.IEventService
            public int getOpenCameraStatusChanged(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    if (!this.mRemote.transact(148, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getOpenCameraStatusChanged(i);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public static boolean setDefaultImpl(IEventService iEventService) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (iEventService == null) {
                return false;
            }
            Proxy.sDefaultImpl = iEventService;
            return true;
        }

        public static IEventService getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }
    }
}
