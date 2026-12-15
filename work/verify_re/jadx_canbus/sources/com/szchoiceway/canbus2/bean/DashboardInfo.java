package com.szchoiceway.canbus2.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class DashboardInfo implements Parcelable {
    public static final Parcelable.Creator<DashboardInfo> CREATOR = new Parcelable.Creator<DashboardInfo>() { // from class: com.szchoiceway.canbus2.bean.DashboardInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DashboardInfo createFromParcel(Parcel in) {
            return new DashboardInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DashboardInfo[] newArray(int size) {
            return new DashboardInfo[size];
        }
    };
    private String averageFuelConsumption;
    private boolean bAbs;
    private boolean bBrakeSys;
    private boolean bBrakeSysWarning;
    private boolean bCreep;
    private boolean bEsp;
    private boolean bVps;
    private boolean backupLamp;
    private String batteryTemp;
    private String batteryVoltage;
    private int batteryVoltageWarning;
    private int chargingLimit;
    private boolean cleaningFluidStatus;
    private String curFuelConsumption;
    private int driveMode;
    private boolean driverSafetyBelt;
    private String drivingMileage;
    private boolean frontFogLamp;
    private String frontLeftTyrePressure;
    private String frontRightTyrePressure;
    private int gearInfo;
    private boolean handbrake;
    private int hangGrade;
    private boolean highBeam;
    private int iAutoLight;
    private int iAverageFuelConsumption;
    private int iAverageFuelConsumptionUnit;
    private int iCurFuelConsumption;
    private int iDifferentialLock;
    private int iDistanceUnit;
    private int iFLTyrePressureWarn;
    private int iFRTyrePressureWarn;
    private int iFuelConsumptionUnit;
    private int iInstFuelConsProgress;
    private int iOilLife;
    private int iRLTyrePressureWarn;
    private int iRRTyrePressureWarn;
    private int iRemainingPower;
    private int iSpeed;
    private int iTrailerBrakeState;
    private int iTrailerPercent;
    private int iTrip1AverageFuelCons;
    private int iTrip1AverageSpeed;
    private int iTrip1Mileage;
    private int iTrip1RangeMile;
    private int iTrip1Time;
    private int iTrip2AverageFuelCons;
    private int iTrip2AverageSpeed;
    private int iTrip2Mileage;
    private int iTrip2RangeMile;
    private int iTrip2Time;
    private String innage;
    private boolean isAirbagAlarm;
    private boolean isAutoParkOn;
    private boolean isParkingWarn;
    private boolean isRadarOn;
    private boolean isSystemFailure;
    private boolean isVehicleSystemAlarm;
    private boolean leftSignal;
    private boolean lowBeam;
    private String mileageA;
    private String mileageB;
    private int oilLevelWarning;
    private String oilPressure;
    private String oilTemp;
    private String outsideTemperature;
    private boolean passengerSafetyBelt;
    private String rangeMile;
    private boolean readyStatus;
    private boolean rearFogLamp;
    private String rearLeftTyrePressure;
    private String rearRightTyrePressure;
    private boolean rightSignal;
    private String spareTyrePressure;
    private String speed;
    private boolean stopLamp;
    private String tirePressureWarning;
    private String totalMile;
    private String trailerGain;
    private String trailerTripDistance;
    private String transTemp;
    private String trip1AverageSpeed;
    private String trip2AverageFuelCons;
    private String trip2AverageSpeed;
    private boolean warningLamp;
    private String waterTemp;
    private boolean widthLamp;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public DashboardInfo() {
        this.driverSafetyBelt = false;
        this.passengerSafetyBelt = false;
        this.handbrake = false;
        this.batteryVoltage = "--";
        this.outsideTemperature = "--";
        this.drivingMileage = "--";
        this.innage = "--";
        this.oilLevelWarning = 0;
        this.batteryVoltageWarning = 0;
        this.gearInfo = 0;
        this.highBeam = false;
        this.lowBeam = false;
        this.frontFogLamp = false;
        this.rearFogLamp = false;
        this.leftSignal = false;
        this.rightSignal = false;
        this.cleaningFluidStatus = false;
        this.widthLamp = false;
        this.backupLamp = false;
        this.stopLamp = false;
        this.warningLamp = false;
        this.frontLeftTyrePressure = "";
        this.frontRightTyrePressure = "";
        this.rearLeftTyrePressure = "";
        this.rearRightTyrePressure = "";
        this.spareTyrePressure = "";
        this.mileageA = "";
        this.mileageB = "";
        this.rangeMile = "";
        this.totalMile = "";
        this.hangGrade = 0;
        this.oilTemp = "";
        this.waterTemp = "";
        this.tirePressureWarning = "";
        this.driveMode = 0;
        this.speed = "--";
        this.averageFuelConsumption = "--";
        this.iDistanceUnit = 0;
        this.iFuelConsumptionUnit = 0;
        this.iAverageFuelConsumption = 0;
        this.iInstFuelConsProgress = 0;
        this.iTrip1Time = 0;
        this.iTrip2Time = 0;
        this.iTrip1Mileage = 0;
        this.iTrip2Mileage = 0;
        this.iTrip1RangeMile = 0;
        this.iTrip2RangeMile = 0;
        this.iTrip1AverageFuelCons = 0;
        this.iTrip2AverageFuelCons = 0;
        this.iFLTyrePressureWarn = 0;
        this.iFRTyrePressureWarn = 0;
        this.iRLTyrePressureWarn = 0;
        this.iRRTyrePressureWarn = 0;
        this.iOilLife = 0;
        this.curFuelConsumption = "--";
        this.trip1AverageSpeed = "--";
        this.trip2AverageSpeed = "--";
        this.transTemp = "";
        this.oilPressure = "";
        this.trip2AverageFuelCons = "--";
        this.iCurFuelConsumption = 0;
        this.iTrip1AverageSpeed = 0;
        this.iTrip2AverageSpeed = 0;
        this.iSpeed = 0;
        this.isAutoParkOn = false;
        this.isRadarOn = false;
        this.iRemainingPower = 0;
        this.isParkingWarn = false;
        this.isVehicleSystemAlarm = false;
        this.isAirbagAlarm = false;
        this.isSystemFailure = false;
        this.readyStatus = false;
        this.bCreep = false;
        this.bVps = false;
        this.chargingLimit = 0;
        this.bEsp = false;
        this.bAbs = false;
        this.bBrakeSysWarning = false;
        this.bBrakeSys = false;
        this.iDifferentialLock = 0;
        this.iAverageFuelConsumptionUnit = 0;
        this.iAutoLight = 0;
        this.batteryTemp = "";
        this.trailerTripDistance = "";
        this.trailerGain = "";
        this.iTrailerBrakeState = 0;
        this.iTrailerPercent = 0;
    }

    protected DashboardInfo(Parcel in) {
        this.driverSafetyBelt = false;
        this.passengerSafetyBelt = false;
        this.handbrake = false;
        this.batteryVoltage = "--";
        this.outsideTemperature = "--";
        this.drivingMileage = "--";
        this.innage = "--";
        this.oilLevelWarning = 0;
        this.batteryVoltageWarning = 0;
        this.gearInfo = 0;
        this.highBeam = false;
        this.lowBeam = false;
        this.frontFogLamp = false;
        this.rearFogLamp = false;
        this.leftSignal = false;
        this.rightSignal = false;
        this.cleaningFluidStatus = false;
        this.widthLamp = false;
        this.backupLamp = false;
        this.stopLamp = false;
        this.warningLamp = false;
        this.frontLeftTyrePressure = "";
        this.frontRightTyrePressure = "";
        this.rearLeftTyrePressure = "";
        this.rearRightTyrePressure = "";
        this.spareTyrePressure = "";
        this.mileageA = "";
        this.mileageB = "";
        this.rangeMile = "";
        this.totalMile = "";
        this.hangGrade = 0;
        this.oilTemp = "";
        this.waterTemp = "";
        this.tirePressureWarning = "";
        this.driveMode = 0;
        this.speed = "--";
        this.averageFuelConsumption = "--";
        this.iDistanceUnit = 0;
        this.iFuelConsumptionUnit = 0;
        this.iAverageFuelConsumption = 0;
        this.iInstFuelConsProgress = 0;
        this.iTrip1Time = 0;
        this.iTrip2Time = 0;
        this.iTrip1Mileage = 0;
        this.iTrip2Mileage = 0;
        this.iTrip1RangeMile = 0;
        this.iTrip2RangeMile = 0;
        this.iTrip1AverageFuelCons = 0;
        this.iTrip2AverageFuelCons = 0;
        this.iFLTyrePressureWarn = 0;
        this.iFRTyrePressureWarn = 0;
        this.iRLTyrePressureWarn = 0;
        this.iRRTyrePressureWarn = 0;
        this.iOilLife = 0;
        this.curFuelConsumption = "--";
        this.trip1AverageSpeed = "--";
        this.trip2AverageSpeed = "--";
        this.transTemp = "";
        this.oilPressure = "";
        this.trip2AverageFuelCons = "--";
        this.iCurFuelConsumption = 0;
        this.iTrip1AverageSpeed = 0;
        this.iTrip2AverageSpeed = 0;
        this.iSpeed = 0;
        this.isAutoParkOn = false;
        this.isRadarOn = false;
        this.iRemainingPower = 0;
        this.isParkingWarn = false;
        this.isVehicleSystemAlarm = false;
        this.isAirbagAlarm = false;
        this.isSystemFailure = false;
        this.readyStatus = false;
        this.bCreep = false;
        this.bVps = false;
        this.chargingLimit = 0;
        this.bEsp = false;
        this.bAbs = false;
        this.bBrakeSysWarning = false;
        this.bBrakeSys = false;
        this.iDifferentialLock = 0;
        this.iAverageFuelConsumptionUnit = 0;
        this.iAutoLight = 0;
        this.batteryTemp = "";
        this.trailerTripDistance = "";
        this.trailerGain = "";
        this.iTrailerBrakeState = 0;
        this.iTrailerPercent = 0;
        this.driverSafetyBelt = in.readByte() != 0;
        this.passengerSafetyBelt = in.readByte() != 0;
        this.handbrake = in.readByte() != 0;
        this.batteryVoltage = in.readStringNoHelper();
        this.outsideTemperature = in.readStringNoHelper();
        this.drivingMileage = in.readStringNoHelper();
        this.innage = in.readStringNoHelper();
        this.oilLevelWarning = in.readInt();
        this.batteryVoltageWarning = in.readInt();
        this.gearInfo = in.readInt();
        this.highBeam = in.readByte() != 0;
        this.lowBeam = in.readByte() != 0;
        this.frontFogLamp = in.readByte() != 0;
        this.rearFogLamp = in.readByte() != 0;
        this.leftSignal = in.readByte() != 0;
        this.rightSignal = in.readByte() != 0;
        this.cleaningFluidStatus = in.readByte() != 0;
        this.widthLamp = in.readByte() != 0;
        this.backupLamp = in.readByte() != 0;
        this.stopLamp = in.readByte() != 0;
        this.warningLamp = in.readByte() != 0;
        this.frontLeftTyrePressure = in.readStringNoHelper();
        this.frontRightTyrePressure = in.readStringNoHelper();
        this.rearLeftTyrePressure = in.readStringNoHelper();
        this.rearRightTyrePressure = in.readStringNoHelper();
        this.spareTyrePressure = in.readStringNoHelper();
        this.mileageA = in.readStringNoHelper();
        this.mileageB = in.readStringNoHelper();
        this.rangeMile = in.readStringNoHelper();
        this.totalMile = in.readStringNoHelper();
        this.oilTemp = in.readStringNoHelper();
        this.waterTemp = in.readStringNoHelper();
        this.tirePressureWarning = in.readStringNoHelper();
        this.hangGrade = in.readInt();
        this.driveMode = in.readInt();
        this.speed = in.readStringNoHelper();
        this.averageFuelConsumption = in.readStringNoHelper();
        this.iDistanceUnit = in.readInt();
        this.iFuelConsumptionUnit = in.readInt();
        this.iAverageFuelConsumption = in.readInt();
        this.iInstFuelConsProgress = in.readInt();
        this.iTrip1Time = in.readInt();
        this.iTrip2Time = in.readInt();
        this.iTrip1Mileage = in.readInt();
        this.iTrip2Mileage = in.readInt();
        this.iTrip1RangeMile = in.readInt();
        this.iTrip2RangeMile = in.readInt();
        this.iTrip1AverageFuelCons = in.readInt();
        this.iTrip2AverageFuelCons = in.readInt();
        this.iFLTyrePressureWarn = in.readInt();
        this.iFRTyrePressureWarn = in.readInt();
        this.iRLTyrePressureWarn = in.readInt();
        this.iRRTyrePressureWarn = in.readInt();
        this.iOilLife = in.readInt();
        this.curFuelConsumption = in.readStringNoHelper();
        this.trip1AverageSpeed = in.readStringNoHelper();
        this.trip2AverageSpeed = in.readStringNoHelper();
        this.transTemp = in.readStringNoHelper();
        this.oilPressure = in.readStringNoHelper();
        this.trip2AverageFuelCons = in.readStringNoHelper();
        this.iCurFuelConsumption = in.readInt();
        this.iTrip1AverageSpeed = in.readInt();
        this.iTrip2AverageSpeed = in.readInt();
        this.iSpeed = in.readInt();
        this.isAutoParkOn = in.readByte() != 0;
        this.isRadarOn = in.readByte() != 0;
        this.iRemainingPower = in.readInt();
        this.isParkingWarn = in.readByte() != 0;
        this.isVehicleSystemAlarm = in.readByte() != 0;
        this.isAirbagAlarm = in.readByte() != 0;
        this.isSystemFailure = in.readByte() != 0;
        this.readyStatus = in.readByte() != 0;
        this.bCreep = in.readByte() != 0;
        this.bVps = in.readByte() != 0;
        this.chargingLimit = in.readInt();
        this.bEsp = in.readByte() != 0;
        this.bAbs = in.readByte() != 0;
        this.bBrakeSysWarning = in.readByte() != 0;
        this.bBrakeSys = in.readByte() != 0;
        this.iDifferentialLock = in.readByte();
        this.iAverageFuelConsumptionUnit = in.readInt();
        this.iAutoLight = in.readInt();
        this.batteryTemp = in.readStringNoHelper();
        this.trailerTripDistance = in.readStringNoHelper();
        this.trailerGain = in.readStringNoHelper();
        this.iTrailerBrakeState = in.readInt();
        this.iTrailerPercent = in.readInt();
    }

    public boolean isDriverSafetyBelt() {
        return this.driverSafetyBelt;
    }

    public void setDriverSafetyBelt(boolean driverSafetyBelt) {
        this.driverSafetyBelt = driverSafetyBelt;
    }

    public boolean isPassengerSafetyBelt() {
        return this.passengerSafetyBelt;
    }

    public void setPassengerSafetyBelt(boolean passengerSafetyBelt) {
        this.passengerSafetyBelt = passengerSafetyBelt;
    }

    public boolean isHandbrake() {
        return this.handbrake;
    }

    public void setHandbrake(boolean handbrake) {
        this.handbrake = handbrake;
    }

    public String getBatteryVoltage() {
        return this.batteryVoltage;
    }

    public void setBatteryVoltage(String batteryVoltage) {
        this.batteryVoltage = batteryVoltage;
    }

    public String getOutsideTemperature() {
        return this.outsideTemperature;
    }

    public void setOutsideTemperature(String outsideTemperature) {
        this.outsideTemperature = outsideTemperature;
    }

    public String getDrivingMileage() {
        return this.drivingMileage;
    }

    public void setDrivingMileage(String drivingMileage) {
        this.drivingMileage = drivingMileage;
    }

    public String getInnage() {
        return this.innage;
    }

    public void setInnage(String innage) {
        this.innage = innage;
    }

    public int getOilLevelWarning() {
        return this.oilLevelWarning;
    }

    public void setOilLevelWarning(int oilLevelWarning) {
        this.oilLevelWarning = oilLevelWarning;
    }

    public int getBatteryVoltageWarning() {
        return this.batteryVoltageWarning;
    }

    public void setBatteryVoltageWarning(int batteryVoltageWarning) {
        this.batteryVoltageWarning = batteryVoltageWarning;
    }

    public int getGearInfo() {
        return this.gearInfo;
    }

    public void setGearInfo(int gearInfo) {
        this.gearInfo = gearInfo;
    }

    public void setHangGrade(int hangGrade) {
        this.hangGrade = hangGrade;
    }

    public int getHangGrade() {
        return this.hangGrade;
    }

    public boolean isHighBeam() {
        return this.highBeam;
    }

    public void setHighBeam(boolean highBeam) {
        this.highBeam = highBeam;
    }

    public boolean isLowBeam() {
        return this.lowBeam;
    }

    public void setLowBeam(boolean lowBeam) {
        this.lowBeam = lowBeam;
    }

    public boolean isFrontFogLamp() {
        return this.frontFogLamp;
    }

    public void setFrontFogLamp(boolean frontFogLamp) {
        this.frontFogLamp = frontFogLamp;
    }

    public boolean isRearFogLamp() {
        return this.rearFogLamp;
    }

    public void setRearFogLamp(boolean rearFogLamp) {
        this.rearFogLamp = rearFogLamp;
    }

    public boolean isLeftSignal() {
        return this.leftSignal;
    }

    public void setLeftSignal(boolean leftSignal) {
        this.leftSignal = leftSignal;
    }

    public boolean isRightSignal() {
        return this.rightSignal;
    }

    public void setRightSignal(boolean rightSignal) {
        this.rightSignal = rightSignal;
    }

    public boolean isCleaningFluidStatus() {
        return this.cleaningFluidStatus;
    }

    public void setCleaningFluidStatus(boolean cleaningFluidStatus) {
        this.cleaningFluidStatus = cleaningFluidStatus;
    }

    public boolean isWidthLamp() {
        return this.widthLamp;
    }

    public void setWidthLamp(boolean widthLamp) {
        this.widthLamp = widthLamp;
    }

    public boolean isBackupLamp() {
        return this.backupLamp;
    }

    public void setBackupLamp(boolean backupLamp) {
        this.backupLamp = backupLamp;
    }

    public boolean isStopLamp() {
        return this.stopLamp;
    }

    public void setStopLamp(boolean stopLamp) {
        this.stopLamp = stopLamp;
    }

    public boolean isWarningLamp() {
        return this.warningLamp;
    }

    public void setWarningLamp(boolean warningLamp) {
        this.warningLamp = warningLamp;
    }

    public String getFrontLeftTyrePressure() {
        return this.frontLeftTyrePressure;
    }

    public void setFrontLeftTyrePressure(String frontLeftTyrePressure) {
        this.frontLeftTyrePressure = frontLeftTyrePressure;
    }

    public String getFrontRightTyrePressure() {
        return this.frontRightTyrePressure;
    }

    public void setFrontRightTyrePressure(String frontRightTyrePressure) {
        this.frontRightTyrePressure = frontRightTyrePressure;
    }

    public String getRearLeftTyrePressure() {
        return this.rearLeftTyrePressure;
    }

    public void setRearLeftTyrePressure(String rearLeftTyrePressure) {
        this.rearLeftTyrePressure = rearLeftTyrePressure;
    }

    public String getRearRightTyrePressure() {
        return this.rearRightTyrePressure;
    }

    public void setRearRightTyrePressure(String rearRightTyrePressure) {
        this.rearRightTyrePressure = rearRightTyrePressure;
    }

    public String getSpareTyrePressure() {
        return this.spareTyrePressure;
    }

    public void setSpareTyrePressure(String spareTyrePressure) {
        this.spareTyrePressure = spareTyrePressure;
    }

    public String getMileageA() {
        return this.mileageA;
    }

    public void setMileageA(String mileageA) {
        this.mileageA = mileageA;
    }

    public String getMileageB() {
        return this.mileageB;
    }

    public void setMileageB(String mileageB) {
        this.mileageB = mileageB;
    }

    public String getRangeMile() {
        return this.rangeMile;
    }

    public void setRangeMile(String rangeMile) {
        this.rangeMile = rangeMile;
    }

    public String getTotalMile() {
        return this.totalMile;
    }

    public void setTotalMile(String totalMile) {
        this.totalMile = totalMile;
    }

    public String getOilTemp() {
        return this.oilTemp;
    }

    public void setOilTemp(String oilTemp) {
        this.oilTemp = oilTemp;
    }

    public String getWaterTemp() {
        return this.waterTemp;
    }

    public void setWaterTemp(String waterTemp) {
        this.waterTemp = waterTemp;
    }

    public String getTirePressureWarning() {
        return this.tirePressureWarning;
    }

    public void setTirePressureWarning(String tirePressureWarning) {
        this.tirePressureWarning = tirePressureWarning;
    }

    public void setDriveMode(int mode) {
        this.driveMode = mode;
    }

    public int getDriveMode() {
        return this.driveMode;
    }

    public String getSpeed() {
        return this.speed;
    }

    public void setSpeed(String speed) {
        this.speed = speed;
    }

    public String getAverageFuelConsumption() {
        return this.averageFuelConsumption;
    }

    public void setAverageFuelConsumption(String averageFuelConsumption) {
        this.averageFuelConsumption = averageFuelConsumption;
    }

    public int getDistanceUnit() {
        return this.iDistanceUnit;
    }

    public void setDistanceUnit(int iDistanceUnit) {
        this.iDistanceUnit = iDistanceUnit;
    }

    public int getFuelConsumptionUnit() {
        return this.iFuelConsumptionUnit;
    }

    public void setFuelConsumptionUnit(int iFuelConsumptionUnit) {
        this.iFuelConsumptionUnit = iFuelConsumptionUnit;
    }

    public int getAverageFuelCons() {
        return this.iAverageFuelConsumption;
    }

    public void setAverageFuelCons(int iAverageFuelConsumption) {
        this.iAverageFuelConsumption = iAverageFuelConsumption;
    }

    public int getInstFuelConsProgress() {
        return this.iInstFuelConsProgress;
    }

    public void setInstFuelConsProgress(int iInstFuelConsProgress) {
        this.iInstFuelConsProgress = iInstFuelConsProgress;
    }

    public int getTrip1Time() {
        return this.iTrip1Time;
    }

    public void setTrip1Time(int iTrip1Time) {
        this.iTrip1Time = iTrip1Time;
    }

    public int getTrip2Time() {
        return this.iTrip2Time;
    }

    public void setTrip2Time(int iTrip2Time) {
        this.iTrip2Time = iTrip2Time;
    }

    public int getTrip1Mileage() {
        return this.iTrip1Mileage;
    }

    public void setTrip1Mileage(int iTrip1Mileage) {
        this.iTrip1Mileage = iTrip1Mileage;
    }

    public int getTrip2Mileage() {
        return this.iTrip2Mileage;
    }

    public void setTrip2Mileage(int iTrip2Mileage) {
        this.iTrip2Mileage = iTrip2Mileage;
    }

    public int getTrip1RangeMile() {
        return this.iTrip1RangeMile;
    }

    public void setTrip1RangeMile(int iTrip1RangeMile) {
        this.iTrip1RangeMile = iTrip1RangeMile;
    }

    public int getTrip2RangeMile() {
        return this.iTrip2RangeMile;
    }

    public void setTrip2RangeMile(int iTrip2RangeMile) {
        this.iTrip2RangeMile = iTrip2RangeMile;
    }

    public int getTrip1AverageFuelCons() {
        return this.iTrip1AverageFuelCons;
    }

    public void setTrip1AverageFuelCons(int iTrip1AverageFuelCons) {
        this.iTrip1AverageFuelCons = iTrip1AverageFuelCons;
    }

    public int getTrip2AverageFuelCons() {
        return this.iTrip2AverageFuelCons;
    }

    public void setTrip2AverageFuelCons(int iTrip2AverageFuelCons) {
        this.iTrip2AverageFuelCons = iTrip2AverageFuelCons;
    }

    public int getFLTyrePressureWarn() {
        return this.iFLTyrePressureWarn;
    }

    public void setFLTyrePressureWarn(int iFLTyrePressureWarn) {
        this.iFLTyrePressureWarn = iFLTyrePressureWarn;
    }

    public int getFRTyrePressureWarn() {
        return this.iFRTyrePressureWarn;
    }

    public void setFRTyrePressureWarn(int iFRTyrePressureWarn) {
        this.iFRTyrePressureWarn = iFRTyrePressureWarn;
    }

    public int getRLTyrePressureWarn() {
        return this.iRLTyrePressureWarn;
    }

    public void setRLTyrePressureWarn(int iRLTyrePressureWarn) {
        this.iRLTyrePressureWarn = iRLTyrePressureWarn;
    }

    public int getRRTyrePressureWarn() {
        return this.iRRTyrePressureWarn;
    }

    public void setRRTyrePressureWarn(int iRRTyrePressureWarn) {
        this.iRRTyrePressureWarn = iRRTyrePressureWarn;
    }

    public int getOilLife() {
        return this.iOilLife;
    }

    public void setOilLife(int iOilLife) {
        this.iOilLife = iOilLife;
    }

    public String getCurFuelConsumption() {
        return this.curFuelConsumption;
    }

    public void setCurFuelConsumption(String curFuelConsumption) {
        this.curFuelConsumption = curFuelConsumption;
    }

    public String getTrip1AverageSpeed() {
        return this.trip1AverageSpeed;
    }

    public void setTrip1AverageSpeed(String trip1AverageSpeed) {
        this.trip1AverageSpeed = trip1AverageSpeed;
    }

    public String getTrip2AverageSpeed() {
        return this.trip2AverageSpeed;
    }

    public void setTrip2AverageSpeed(String trip2AverageSpeed) {
        this.trip2AverageSpeed = trip2AverageSpeed;
    }

    public String getTransTemp() {
        return this.transTemp;
    }

    public void setTransTemp(String transTemp) {
        this.transTemp = transTemp;
    }

    public String getOilPressure() {
        return this.oilPressure;
    }

    public void setOilPressure(String oilPressure) {
        this.oilPressure = oilPressure;
    }

    public String getTrip2AverageFuelConsumption() {
        return this.trip2AverageFuelCons;
    }

    public void setTrip2AverageFuelConsumption(String trip2AverageFuelCons) {
        this.trip2AverageFuelCons = trip2AverageFuelCons;
    }

    public int getCurFuelConsumptionInt() {
        return this.iCurFuelConsumption;
    }

    public void setCurFuelConsumptionInt(int iCurFuelConsumption) {
        this.iCurFuelConsumption = iCurFuelConsumption;
    }

    public int getTrip1AverageSpeedInt() {
        return this.iTrip1AverageSpeed;
    }

    public void setTrip1AverageSpeedInt(int iTrip1AverageSpeed) {
        this.iTrip1AverageSpeed = iTrip1AverageSpeed;
    }

    public int getTrip2AverageSpeedInt() {
        return this.iTrip2AverageSpeed;
    }

    public void setTrip2AverageSpeedInt(int iTrip2AverageSpeed) {
        this.iTrip2AverageSpeed = iTrip2AverageSpeed;
    }

    public int getSpeedInt() {
        return this.iSpeed;
    }

    public void setSpeedInt(int iSpeed) {
        this.iSpeed = iSpeed;
    }

    public boolean isAutoParkOn() {
        return this.isAutoParkOn;
    }

    public void setAutoParkOn(boolean autoParkOn) {
        this.isAutoParkOn = autoParkOn;
    }

    public boolean isRadarOn() {
        return this.isRadarOn;
    }

    public void setRadarOn(boolean radarOn) {
        this.isRadarOn = radarOn;
    }

    public int getRemainingPower() {
        return this.iRemainingPower;
    }

    public void setRemainingPower(int iRemainingPower) {
        this.iRemainingPower = iRemainingPower;
    }

    public boolean isParkingWarn() {
        return this.isParkingWarn;
    }

    public void setParkingWarn(boolean isParkingWarn) {
        this.isParkingWarn = isParkingWarn;
    }

    public boolean isVehicleSystemAlarm() {
        return this.isVehicleSystemAlarm;
    }

    public void setVehicleSystemAlarm(boolean isVehicleSystemAlarm) {
        this.isVehicleSystemAlarm = isVehicleSystemAlarm;
    }

    public boolean isAirbagAlarm() {
        return this.isAirbagAlarm;
    }

    public void setAirbagAlarm(boolean isAirbagAlarm) {
        this.isAirbagAlarm = isAirbagAlarm;
    }

    public boolean isSystemFailure() {
        return this.isSystemFailure;
    }

    public void setSystemFailure(boolean isSystemFailure) {
        this.isSystemFailure = isSystemFailure;
    }

    public boolean isReady() {
        return this.readyStatus;
    }

    public void setReady(boolean readyStatus) {
        this.readyStatus = readyStatus;
    }

    public boolean isVps() {
        return this.bVps;
    }

    public void setVps(boolean bVps) {
        this.bVps = bVps;
    }

    public boolean isCreep() {
        return this.bCreep;
    }

    public void setCreep(boolean bCreep) {
        this.bCreep = bCreep;
    }

    public int getChargingLimit() {
        return this.chargingLimit;
    }

    public void setChargingLimit(int chargingLimit) {
        this.chargingLimit = chargingLimit;
    }

    public boolean isEsp() {
        return this.bEsp;
    }

    public void setEsp(boolean bEsp) {
        this.bEsp = bEsp;
    }

    public boolean isAbs() {
        return this.bAbs;
    }

    public void setAbs(boolean bAbs) {
        this.bAbs = bAbs;
    }

    public boolean isBrakeSysWarn() {
        return this.bBrakeSysWarning;
    }

    public void setSysWarn(boolean bBrakeSysWarning) {
        this.bBrakeSysWarning = bBrakeSysWarning;
    }

    public boolean isBrakeSys() {
        return this.bBrakeSys;
    }

    public void setBrakeSys(boolean bBrakeSys) {
        this.bBrakeSys = bBrakeSys;
    }

    public int getDifferentialLock() {
        return this.iDifferentialLock;
    }

    public void setDifferentialLock(int iDifferentialLock) {
        this.iDifferentialLock = iDifferentialLock;
    }

    public int getAverageFuelConsumptionUnit() {
        return this.iAverageFuelConsumptionUnit;
    }

    public void setAverageFuelConsumptionUnit(int iAverageFuelConsumptionUnit) {
        this.iAverageFuelConsumptionUnit = iAverageFuelConsumptionUnit;
    }

    public int getAutoLight() {
        return this.iAutoLight;
    }

    public void setAutoLight(int iAutoLight) {
        this.iAutoLight = iAutoLight;
    }

    public String getBatteryTemp() {
        return this.batteryTemp;
    }

    public void setBatteryTemp(String batteryTemp) {
        this.batteryTemp = batteryTemp;
    }

    public String getTrailerTripDistance() {
        return this.trailerTripDistance;
    }

    public void setTrailerTripDistance(String trailerTripDistance) {
        this.trailerTripDistance = trailerTripDistance;
    }

    public String getTrailerGain() {
        return this.trailerGain;
    }

    public void setTrailerGain(String trailerGain) {
        this.trailerGain = trailerGain;
    }

    public int getTrailerBrakeState() {
        return this.iTrailerBrakeState;
    }

    public void setTrailerBrakeState(int iTrailerBrakeState) {
        this.iTrailerBrakeState = iTrailerBrakeState;
    }

    public int getTrailerPercent() {
        return this.iTrailerPercent;
    }

    public void setTrailerPercent(int iTrailerPercent) {
        this.iTrailerPercent = iTrailerPercent;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.driverSafetyBelt ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.passengerSafetyBelt ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.handbrake ? (byte) 1 : (byte) 0);
        parcel.writeStringNoHelper(this.batteryVoltage);
        parcel.writeStringNoHelper(this.outsideTemperature);
        parcel.writeStringNoHelper(this.drivingMileage);
        parcel.writeStringNoHelper(this.innage);
        parcel.writeInt(this.oilLevelWarning);
        parcel.writeInt(this.batteryVoltageWarning);
        parcel.writeInt(this.gearInfo);
        parcel.writeByte(this.highBeam ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.lowBeam ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.frontFogLamp ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.rearFogLamp ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.leftSignal ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.rightSignal ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.cleaningFluidStatus ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.widthLamp ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.backupLamp ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.stopLamp ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.warningLamp ? (byte) 1 : (byte) 0);
        parcel.writeStringNoHelper(this.frontLeftTyrePressure);
        parcel.writeStringNoHelper(this.frontRightTyrePressure);
        parcel.writeStringNoHelper(this.rearLeftTyrePressure);
        parcel.writeStringNoHelper(this.rearRightTyrePressure);
        parcel.writeStringNoHelper(this.spareTyrePressure);
        parcel.writeStringNoHelper(this.mileageA);
        parcel.writeStringNoHelper(this.mileageB);
        parcel.writeStringNoHelper(this.rangeMile);
        parcel.writeStringNoHelper(this.totalMile);
        parcel.writeStringNoHelper(this.oilTemp);
        parcel.writeStringNoHelper(this.waterTemp);
        parcel.writeStringNoHelper(this.tirePressureWarning);
        parcel.writeInt(this.hangGrade);
        parcel.writeInt(this.driveMode);
        parcel.writeStringNoHelper(this.speed);
        parcel.writeStringNoHelper(this.averageFuelConsumption);
        parcel.writeInt(this.iDistanceUnit);
        parcel.writeInt(this.iFuelConsumptionUnit);
        parcel.writeInt(this.iAverageFuelConsumption);
        parcel.writeInt(this.iInstFuelConsProgress);
        parcel.writeInt(this.iTrip1Time);
        parcel.writeInt(this.iTrip2Time);
        parcel.writeInt(this.iTrip1Mileage);
        parcel.writeInt(this.iTrip2Mileage);
        parcel.writeInt(this.iTrip1RangeMile);
        parcel.writeInt(this.iTrip2RangeMile);
        parcel.writeInt(this.iTrip1AverageFuelCons);
        parcel.writeInt(this.iTrip2AverageFuelCons);
        parcel.writeInt(this.iFLTyrePressureWarn);
        parcel.writeInt(this.iFRTyrePressureWarn);
        parcel.writeInt(this.iRLTyrePressureWarn);
        parcel.writeInt(this.iRRTyrePressureWarn);
        parcel.writeInt(this.iOilLife);
        parcel.writeStringNoHelper(this.curFuelConsumption);
        parcel.writeStringNoHelper(this.trip1AverageSpeed);
        parcel.writeStringNoHelper(this.trip2AverageSpeed);
        parcel.writeStringNoHelper(this.transTemp);
        parcel.writeStringNoHelper(this.oilPressure);
        parcel.writeStringNoHelper(this.trip2AverageFuelCons);
        parcel.writeInt(this.iCurFuelConsumption);
        parcel.writeInt(this.iTrip1AverageSpeed);
        parcel.writeInt(this.iTrip2AverageSpeed);
        parcel.writeInt(this.iSpeed);
        parcel.writeByte(this.isAutoParkOn ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isRadarOn ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.iRemainingPower);
        parcel.writeByte(this.isParkingWarn ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isVehicleSystemAlarm ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isAirbagAlarm ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isSystemFailure ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.readyStatus ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.bCreep ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.bVps ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.chargingLimit);
        parcel.writeByte(this.bEsp ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.bAbs ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.bBrakeSysWarning ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.bBrakeSys ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.iDifferentialLock);
        parcel.writeInt(this.iAverageFuelConsumptionUnit);
        parcel.writeInt(this.iAutoLight);
        parcel.writeStringNoHelper(this.batteryTemp);
        parcel.writeStringNoHelper(this.trailerTripDistance);
        parcel.writeStringNoHelper(this.trailerGain);
        parcel.writeInt(this.iTrailerBrakeState);
        parcel.writeInt(this.iTrailerPercent);
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        DashboardInfo dashboardInfo = (DashboardInfo) o;
        return this.driverSafetyBelt == dashboardInfo.driverSafetyBelt && this.passengerSafetyBelt == dashboardInfo.passengerSafetyBelt && this.handbrake == dashboardInfo.handbrake && this.oilLevelWarning == dashboardInfo.oilLevelWarning && this.batteryVoltageWarning == dashboardInfo.batteryVoltageWarning && this.gearInfo == dashboardInfo.gearInfo && this.highBeam == dashboardInfo.highBeam && this.lowBeam == dashboardInfo.lowBeam && this.frontFogLamp == dashboardInfo.frontFogLamp && this.rearFogLamp == dashboardInfo.rearFogLamp && this.leftSignal == dashboardInfo.leftSignal && this.rightSignal == dashboardInfo.rightSignal && this.cleaningFluidStatus == dashboardInfo.cleaningFluidStatus && this.widthLamp == dashboardInfo.widthLamp && this.backupLamp == dashboardInfo.backupLamp && this.stopLamp == dashboardInfo.stopLamp && this.warningLamp == dashboardInfo.warningLamp && this.batteryVoltage.equals(dashboardInfo.batteryVoltage) && this.outsideTemperature.equals(dashboardInfo.outsideTemperature) && this.drivingMileage.equals(dashboardInfo.drivingMileage) && this.innage.equals(dashboardInfo.innage) && this.frontLeftTyrePressure.equals(dashboardInfo.frontLeftTyrePressure) && this.frontRightTyrePressure.equals(dashboardInfo.frontRightTyrePressure) && this.rearLeftTyrePressure.equals(dashboardInfo.rearLeftTyrePressure) && this.rearRightTyrePressure.equals(dashboardInfo.rearRightTyrePressure) && this.spareTyrePressure.equals(dashboardInfo.spareTyrePressure) && this.mileageA.equals(dashboardInfo.mileageA) && this.mileageB.equals(dashboardInfo.mileageB) && this.rangeMile.equals(dashboardInfo.rangeMile) && this.totalMile.equals(dashboardInfo.totalMile) && this.hangGrade == dashboardInfo.hangGrade && this.oilTemp.equals(dashboardInfo.oilTemp) && this.waterTemp.equals(dashboardInfo.waterTemp) && this.tirePressureWarning.equals(dashboardInfo.tirePressureWarning) && this.driveMode == dashboardInfo.driveMode && this.speed.equals(dashboardInfo.speed) && this.averageFuelConsumption.equals(dashboardInfo.averageFuelConsumption) && this.iDistanceUnit == dashboardInfo.iDistanceUnit && this.iFuelConsumptionUnit == dashboardInfo.iFuelConsumptionUnit && this.iAverageFuelConsumption == dashboardInfo.iAverageFuelConsumption && this.iInstFuelConsProgress == dashboardInfo.iInstFuelConsProgress && this.iTrip1Time == dashboardInfo.iTrip1Time && this.iTrip2Time == dashboardInfo.iTrip2Time && this.iTrip1Mileage == dashboardInfo.iTrip1Mileage && this.iTrip2Mileage == dashboardInfo.iTrip2Mileage && this.iTrip1RangeMile == dashboardInfo.iTrip1RangeMile && this.iTrip2RangeMile == dashboardInfo.iTrip2RangeMile && this.iTrip1AverageFuelCons == dashboardInfo.iTrip1AverageFuelCons && this.iTrip2AverageFuelCons == dashboardInfo.iTrip2AverageFuelCons && this.iFLTyrePressureWarn == dashboardInfo.iFLTyrePressureWarn && this.iFRTyrePressureWarn == dashboardInfo.iFRTyrePressureWarn && this.iRLTyrePressureWarn == dashboardInfo.iRLTyrePressureWarn && this.iRRTyrePressureWarn == dashboardInfo.iRRTyrePressureWarn && this.iOilLife == dashboardInfo.iOilLife && this.curFuelConsumption.equals(dashboardInfo.curFuelConsumption) && this.trip1AverageSpeed.equals(dashboardInfo.trip1AverageSpeed) && this.trip2AverageSpeed.equals(dashboardInfo.trip2AverageSpeed) && this.transTemp.equals(dashboardInfo.transTemp) && this.oilPressure.equals(dashboardInfo.oilPressure) && this.trip2AverageFuelCons.equals(dashboardInfo.trip2AverageFuelCons) && this.iCurFuelConsumption == dashboardInfo.iCurFuelConsumption && this.iTrip1AverageSpeed == dashboardInfo.iTrip1AverageSpeed && this.iTrip2AverageSpeed == dashboardInfo.iTrip2AverageSpeed && this.iSpeed == dashboardInfo.iSpeed && this.isAutoParkOn == dashboardInfo.isAutoParkOn && this.isRadarOn == dashboardInfo.isRadarOn && this.iRemainingPower == dashboardInfo.iRemainingPower && this.isParkingWarn == dashboardInfo.isParkingWarn && this.isVehicleSystemAlarm == dashboardInfo.isVehicleSystemAlarm && this.isAirbagAlarm == dashboardInfo.isAirbagAlarm && this.isSystemFailure == dashboardInfo.isSystemFailure && this.readyStatus == dashboardInfo.readyStatus && this.bCreep == dashboardInfo.bCreep && this.bVps == dashboardInfo.bVps && this.chargingLimit == dashboardInfo.chargingLimit && this.bEsp == dashboardInfo.bEsp && this.bAbs == dashboardInfo.bAbs && this.bBrakeSysWarning == dashboardInfo.bBrakeSysWarning && this.bBrakeSys == dashboardInfo.bBrakeSys && this.iDifferentialLock == dashboardInfo.iDifferentialLock && this.iAverageFuelConsumptionUnit == dashboardInfo.iAverageFuelConsumptionUnit && this.iAutoLight == dashboardInfo.iAutoLight && this.batteryTemp.equals(dashboardInfo.batteryTemp) && this.trailerTripDistance.equals(dashboardInfo.trailerTripDistance) && this.trailerGain.equals(dashboardInfo.trailerGain) && this.iTrailerBrakeState == dashboardInfo.iTrailerBrakeState && this.iTrailerPercent == dashboardInfo.iTrailerPercent;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(this.driverSafetyBelt), Boolean.valueOf(this.passengerSafetyBelt), Boolean.valueOf(this.handbrake), this.batteryVoltage, this.outsideTemperature, this.drivingMileage, this.innage, Integer.valueOf(this.oilLevelWarning), Integer.valueOf(this.batteryVoltageWarning), Integer.valueOf(this.gearInfo), Boolean.valueOf(this.highBeam), Boolean.valueOf(this.lowBeam), Boolean.valueOf(this.frontFogLamp), Boolean.valueOf(this.rearFogLamp), Boolean.valueOf(this.leftSignal), Boolean.valueOf(this.rightSignal), Boolean.valueOf(this.cleaningFluidStatus), Boolean.valueOf(this.widthLamp), Boolean.valueOf(this.backupLamp), Boolean.valueOf(this.stopLamp), Boolean.valueOf(this.warningLamp), this.frontLeftTyrePressure, this.frontRightTyrePressure, this.rearLeftTyrePressure, this.rearRightTyrePressure, this.spareTyrePressure, this.mileageA, this.mileageB, this.rangeMile, this.totalMile, Integer.valueOf(this.hangGrade), this.oilTemp, this.waterTemp, this.tirePressureWarning, Integer.valueOf(this.driveMode), this.speed, this.averageFuelConsumption, Integer.valueOf(this.iDistanceUnit), Integer.valueOf(this.iFuelConsumptionUnit), Integer.valueOf(this.iAverageFuelConsumption), Integer.valueOf(this.iInstFuelConsProgress), Integer.valueOf(this.iTrip1Time), Integer.valueOf(this.iTrip2Time), Integer.valueOf(this.iTrip1Mileage), Integer.valueOf(this.iTrip2Mileage), Integer.valueOf(this.iTrip1RangeMile), Integer.valueOf(this.iTrip2RangeMile), Integer.valueOf(this.iTrip1AverageFuelCons), Integer.valueOf(this.iTrip2AverageFuelCons), Integer.valueOf(this.iFLTyrePressureWarn), Integer.valueOf(this.iFRTyrePressureWarn), Integer.valueOf(this.iRLTyrePressureWarn), Integer.valueOf(this.iRRTyrePressureWarn), Integer.valueOf(this.iOilLife), this.curFuelConsumption, this.trip1AverageSpeed, this.trip2AverageSpeed, this.transTemp, this.oilPressure, this.trip2AverageFuelCons, Integer.valueOf(this.iCurFuelConsumption), Integer.valueOf(this.iTrip1AverageSpeed), Integer.valueOf(this.iTrip2AverageSpeed), Integer.valueOf(this.iSpeed), Boolean.valueOf(this.isAutoParkOn), Boolean.valueOf(this.isRadarOn), Integer.valueOf(this.iRemainingPower), Boolean.valueOf(this.isParkingWarn), Boolean.valueOf(this.isVehicleSystemAlarm), Boolean.valueOf(this.isAirbagAlarm), Boolean.valueOf(this.isSystemFailure), Boolean.valueOf(this.readyStatus), Boolean.valueOf(this.bCreep), Boolean.valueOf(this.bVps), Integer.valueOf(this.chargingLimit), Boolean.valueOf(this.bEsp), Boolean.valueOf(this.bAbs), Boolean.valueOf(this.bBrakeSysWarning), Boolean.valueOf(this.bBrakeSys), Integer.valueOf(this.iDifferentialLock), Integer.valueOf(this.iAverageFuelConsumptionUnit), Integer.valueOf(this.iAutoLight), this.batteryTemp, this.trailerTripDistance, this.trailerGain, Integer.valueOf(this.iTrailerBrakeState), Integer.valueOf(this.iTrailerPercent));
    }

    public String toString() {
        return "DashboardInfo{driverSafetyBelt=" + this.driverSafetyBelt + ", passengerSafetyBelt=" + this.passengerSafetyBelt + ", handbrake=" + this.handbrake + ", batteryVoltage='" + this.batteryVoltage + "', outsideTemperature='" + this.outsideTemperature + "', drivingMileage='" + this.drivingMileage + "', innage='" + this.innage + "', oilLevelWarning=" + this.oilLevelWarning + ", batteryVoltageWarning=" + this.batteryVoltageWarning + ", gearInfo=" + this.gearInfo + ", highBeam=" + this.highBeam + ", lowBeam=" + this.lowBeam + ", frontFogLamp=" + this.frontFogLamp + ", rearFogLamp=" + this.rearFogLamp + ", leftSignal=" + this.leftSignal + ", rightSignal=" + this.rightSignal + ", cleaningFluidStatus=" + this.cleaningFluidStatus + ", widthLamp=" + this.widthLamp + ", backupLamp=" + this.backupLamp + ", stopLamp=" + this.stopLamp + ", warningLamp=" + this.warningLamp + ", frontLeftTyrePressure='" + this.frontLeftTyrePressure + "', frontRightTyrePressure='" + this.frontRightTyrePressure + "', rearLeftTyrePressure='" + this.rearLeftTyrePressure + "', rearRightTyrePressure='" + this.rearRightTyrePressure + "', spareTyrePressure='" + this.spareTyrePressure + "', mileageA='" + this.mileageA + "', mileageB='" + this.mileageB + "', rangeMile='" + this.rangeMile + "', totalMile='" + this.totalMile + "', hangGrade=" + this.hangGrade + ", oilTemp='" + this.oilTemp + "', waterTemp='" + this.waterTemp + "', tirePressureWarning='" + this.tirePressureWarning + "', driveMode=" + this.driveMode + ", speed='" + this.speed + "', averageFuelConsumption='" + this.averageFuelConsumption + "', iDistanceUnit=" + this.iDistanceUnit + ", iFuelConsumptionUnit=" + this.iFuelConsumptionUnit + ", iAverageFuelConsumption=" + this.iAverageFuelConsumption + ", iInstFuelConsProgress=" + this.iInstFuelConsProgress + ", iTrip1Time=" + this.iTrip1Time + ", iTrip2Time=" + this.iTrip2Time + ", iTrip1Mileage=" + this.iTrip1Mileage + ", iTrip2Mileage=" + this.iTrip2Mileage + ", iTrip1RangeMile=" + this.iTrip1RangeMile + ", iTrip2RangeMile=" + this.iTrip2RangeMile + ", iTrip1AverageFuelCons=" + this.iTrip1AverageFuelCons + ", iTrip2AverageFuelCons=" + this.iTrip2AverageFuelCons + ", iFLTyrePressureWarn=" + this.iFLTyrePressureWarn + ", iFRTyrePressureWarn=" + this.iFRTyrePressureWarn + ", iRLTyrePressureWarn=" + this.iRLTyrePressureWarn + ", iRRTyrePressureWarn=" + this.iRRTyrePressureWarn + ", iOilLife=" + this.iOilLife + ", curFuelConsumption='" + this.curFuelConsumption + "', trip1AverageSpeed='" + this.trip1AverageSpeed + "', trip2AverageSpeed='" + this.trip2AverageSpeed + "', transTemp='" + this.transTemp + "', oilPressure='" + this.oilPressure + "', trip2AverageFuelCons='" + this.trip2AverageFuelCons + "', iCurFuelConsumption=" + this.iCurFuelConsumption + ", iTrip1AverageSpeed=" + this.iTrip1AverageSpeed + ", iTrip2AverageSpeed=" + this.iTrip2AverageSpeed + ", iSpeed=" + this.iSpeed + ", isAutoParkOn=" + this.isAutoParkOn + ", isRadarOn=" + this.isRadarOn + ", iRemainingPower='" + this.iRemainingPower + ", isParkingWarn=" + this.isParkingWarn + ", isVehicleSystemAlarm=" + this.isVehicleSystemAlarm + ", isAirbagAlarm=" + this.isAirbagAlarm + ", isSystemFailure=" + this.isSystemFailure + ", readyStatus=" + this.readyStatus + ", bCreep=" + this.bCreep + ", bVps=" + this.bVps + ", chargingLimit=" + this.chargingLimit + ", bEsp=" + this.bEsp + ", bAbs=" + this.bAbs + ", bBrakeSysWarning=" + this.bBrakeSysWarning + ", bBrakeSys=" + this.bBrakeSys + ", iDifferentialLock=" + this.iDifferentialLock + ", iAverageFuelConsumptionUnit=" + this.iAverageFuelConsumptionUnit + ", iAutoLight=" + this.iAutoLight + ", batteryTemp='" + this.batteryTemp + "', trailerTripDistance='" + this.trailerTripDistance + "', trailerGain='" + this.trailerGain + "', iTrailerBrakeState=" + this.iTrailerBrakeState + ", iTrailerPercent=" + this.iTrailerPercent + '}';
    }
}
