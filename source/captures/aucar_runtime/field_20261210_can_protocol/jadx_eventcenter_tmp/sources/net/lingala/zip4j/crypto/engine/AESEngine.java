package net.lingala.zip4j.crypto.engine;

import com.szchoiceway.eventcenter.EventUtils;
import java.lang.reflect.Array;
import net.lingala.zip4j.exception.ZipException;

/* JADX INFO: loaded from: classes.dex */
public class AESEngine {
    private int C0;
    private int C1;
    private int C2;
    private int C3;
    private int rounds;
    private int[][] workingKey = null;
    private static final byte[] S = {EventUtils.MCU_KEY_FAN_ADD, 124, 119, 123, EventUtils.MCU_KEY_MUSIC, EventUtils.MCU_KEY_YIKA_MODE, EventUtils.MCU_KEY_DVR, -59, 48, 1, EventUtils.MCU_KEY_SEEK_UP, EventUtils.MCU_KEY_NUM7, -2, -41, -85, 118, EventUtils.MCU_KEY1_4, -126, EventUtils.MCU_KEY1_3, EventUtils.CMD_RADIO_ONOFF, -6, EventUtils.MCU_KEY_TAB, EventUtils.MCU_KEY_RADIO_PREV, EventUtils.MCU_KEY_PIP, -83, -44, -94, -81, -100, -92, 114, -64, EventUtils.MCU_KEY_JING, -3, -109, 38, 54, 63, -9, EventUtils.MCU_KEY2_10, 52, -91, -27, EventUtils.MCU_KEY_BEEP, 113, -40, EventUtils.MCU_KEY_STMONO, 21, 4, EventUtils.MCU_KEY_WAKE_UP, 35, -61, 24, EventUtils.CMD_SEND_SLEEP_INFOR, 5, -102, 7, 18, EventUtils.CMD_FREQ_SEL, -30, -21, 39, -78, 117, 9, -125, EventUtils.MCU_KEY_NUM8, 26, 27, EventUtils.MCU_KEY_PHONE_APP, EventUtils.MCU_KEY_MAX_AC, EventUtils.CMD_CAN_AIR, EventUtils.MCU_KEY_LOUDNESS, 59, -42, -77, 41, -29, 47, EventUtils.CMD_MCU_SEND_ADDR_84, EventUtils.MCU_KEY_CLEAR, -47, 0, -19, 32, -4, -79, EventUtils.MCU_KEY_AC, EventUtils.MCU_KEY_AIR_MODE, EventUtils.MCU_KEY2_1, -66, 57, 74, 76, EventUtils.MCU_KEY_DUAL, EventUtils.MCU_KEY1_14, EventUtils.MCU_KEY_RADIO_FM, -17, -86, -5, 67, EventUtils.MCU_KEY_SYS_MENU, 51, EventUtils.CMD_MCU_SEND_PASSWORD, 69, -7, 2, EventUtils.CMD_UPGRADE_ACK, 80, 60, -97, -88, EventUtils.MCU_KEY_TFT_LONG_CLOSE, -93, 64, -113, -110, -99, 56, EventUtils.MCU_KEY_TOUCH_CAL, -68, EventUtils.MCU_KEY_XING, -38, 33, 16, -1, EventUtils.MCU_KEY_MOVIE, EventUtils.CMD_CRV_SIYU_COMPASS_STATUS, EventUtils.MCU_KEY1_5, 12, 19, -20, EventUtils.MCU_KEY_AIR_SW, -105, 68, 23, -60, -89, EventUtils.CMD_KEY_AD, 61, EventUtils.MCU_KEY_LEFT_TEMP_ADD, EventUtils.MCU_KEY_BLOW_REVERSE, 25, 115, 96, EventUtils.CMD_MODE_POWERON, EventUtils.MCU_KEY_SYS_WINCE, -36, 34, EventUtils.MCU_KEY_NUM6, -112, -120, 70, -18, EventUtils.MCU_KEY_APPLIST, 20, -34, EventUtils.MCU_KEY_AUTO, 11, -37, -32, EventUtils.MCU_KEY_L_R, EventUtils.MCU_KEY_SEL, 10, 73, 6, 36, EventUtils.MCU_KEY_BLOW_FONT, -62, -45, -84, EventUtils.MCU_KEY_FAN_SUB, -111, EventUtils.CMD_MCU_HDMI_RESOLUTION_INFO, -28, 121, -25, EventUtils.MCU_KEY1_2, 55, 109, EventUtils.CMD_MCU_SEND_RADAR_IR, -43, EventUtils.MCU_KEY_SYS_ESC, -87, EventUtils.MCU_KEY_Explorer_MODE, EventUtils.MCU_KEY_AB, EventUtils.MCU_KEY_NP, -22, EventUtils.MCU_KEY_LEFT_TEMP_SUB, 122, -82, 8, -70, 120, 37, 46, 28, EventUtils.CMD_MCU_ATA_DATA, EventUtils.MCU_KEY_FILE_LIST, -58, -24, -35, 116, 31, 75, -67, EventUtils.MCU_KEY_SPLIT_SCREEN, EventUtils.MCU_KEY_CAR_Gauges, 112, EventUtils.MCU_KEY_CMMB, EventUtils.MCU_KEY_PAUSE, EventUtils.MCU_KEY_CAR_CAM, EventUtils.MCU_KEY_PROG, 3, -10, 14, EventUtils.MCU_KEY_RIGHT_TEMP_SUB, 53, EventUtils.MCU_KEY_SEARCH, -71, EventUtils.MCU_SEND_8825_VALUE, -63, 29, -98, -31, -8, EventUtils.CMD_SEND_ENCODE_STATE, 17, EventUtils.MCU_KEY_AUX, -39, EventUtils.CMD_SEND_APP_3Dh_INFO, EventUtils.CMD_MCU_8836_VALUE_INFO, -101, 30, -121, -23, EventUtils.MCU_KEY1_12, EventUtils.MCU_KEY_RETURN, 40, -33, EventUtils.MCU_KEY_PHONE_LICK, EventUtils.CMD_CAR_AIR, -119, 13, -65, -26, 66, EventUtils.MCU_KEY_SEEK_DN, 65, -103, EventUtils.MCU_KEY_NUM9, 15, -80, EventUtils.MCU_KEY_DVD_MENU, -69, 22};
    private static final int[] rcon = {1, 2, 4, 8, 16, 32, 64, 128, 27, 54, 108, EventUtils.CARTYPE_FORD_YEMA_OLD, 171, 77, 154, 47, 94, EventUtils.CARTYPE_NAVARA_RICHAN, 99, EventUtils.CARTYPE_PAJIELUO_SPORT, 151, 53, 106, EventUtils.CARTYPE_DAOQI_GONGYANG_MID, EventUtils.CARTYPE_TULE_HI, 125, 250, 239, EventUtils.CARTYPE_OLD_TEANA_HI, 145};
    private static final int[] T0 = {-1520213050, -2072216328, -1720223762, -1921287178, 234025727, -1117033514, -1318096930, 1422247313, 1345335392, 50397442, -1452841010, 2099981142, 436141799, 1658312629, -424957107, -1703512340, 1170918031, -1652391393, 1086966153, -2021818886, 368769775, -346465870, -918075506, 200339707, -324162239, 1742001331, -39673249, -357585083, -1080255453, -140204973, -1770884380, 1539358875, -1028147339, 486407649, -1366060227, 1780885068, 1513502316, 1094664062, 49805301, 1338821763, 1546925160, -190470831, 887481809, 150073849, -1821281822, 1943591083, 1395732834, 1058346282, 201589768, 1388824469, 1696801606, 1589887901, 672667696, -1583966665, 251987210, -1248159185, 151455502, 907153956, -1686077413, 1038279391, 652995533, 1764173646, -843926913, -1619692054, 453576978, -1635548387, 1949051992, 773462580, 756751158, -1301385508, -296068428, -73359269, -162377052, 1295727478, 1641469623, -827083907, 2066295122, 1055122397, 1898917726, -1752923117, -179088474, 1758581177, 0, 753790401, 1612718144, 536673507, -927878791, -312779850, -1100322092, 1187761037, -641810841, 1262041458, -565556588, -733197160, -396863312, 1255133061, 1808847035, 720367557, -441800113, 385612781, -985447546, -682799718, 1429418854, -1803188975, -817543798, 284817897, 100794884, -2122350594, -263171936, 1144798328, -1163944155, -475486133, -212774494, -22830243, -1069531008, -1970303227, -1382903233, -1130521311, 1211644016, 83228145, -541279133, -1044990345, 1977277103, 1663115586, 806359072, 452984805, 250868733, 1842533055, 1288555905, 336333848, 890442534, 804056259, -513843266, -1567123659, -867941240, 957814574, 1472513171, -223893675, -2105639172, 1195195770, -1402706744, -413311558, 723065138, -1787595802, -1604296512, -1736343271, -783331426, 2145180835, 1713513028, 2116692564, -1416589253, -2088204277, -901364084, 703524551, -742868885, 1007948840, 2044649127, -497131844, 487262998, 1994120109, 1004593371, 1446130276, 1312438900, 503974420, -615954030, 168166924, 1814307912, -463709000, 1573044895, 1859376061, -273896381, -1503501628, -1466855111, -1533700815, 937747667, -1954973198, 854058965, 1137232011, 1496790894, -1217565222, -1936880383, 1691735473, -766620004, -525751991, -1267962664, -95005012, 133494003, 636152527, -1352309302, -1904575756, -374428089, 403179536, -709182865, -2005370640, 1864705354, 1915629148, 605822008, -240736681, -944458637, 1371981463, 602466507, 2094914977, -1670089496, 555687742, -582268010, -591544991, -2037675251, -2054518257, -1871679264, 1111375484, -994724495, -1436129588, -666351472, 84083462, 32962295, 302911004, -1553899070, 1597322602, -111716434, -793134743, -1853454825, 1489093017, 656219450, -1180787161, 954327513, 335083755, -1281845205, 856756514, -1150719534, 1893325225, -1987146233, -1483434957, -1231316179, 572399164, -1836611819, 552200649, 1238290055, -11184726, 2015897680, 2061492133, -1886614525, -123625127, -2138470135, 386731290, -624967835, 837215959, -968736124, -1201116976, -1019133566, -1332111063, 1999449434, 286199582, -877612933, -61582168, -692339859, 974525996};

    public AESEngine(byte[] bArr) throws ZipException {
        init(bArr);
    }

    private void encryptBlock(int[][] iArr) {
        this.C0 ^= iArr[0][0];
        this.C1 ^= iArr[0][1];
        this.C2 ^= iArr[0][2];
        this.C3 ^= iArr[0][3];
        int i = 1;
        while (i < this.rounds - 1) {
            int[] iArr2 = T0;
            int iShift = (((iArr2[this.C0 & 255] ^ shift(iArr2[(this.C1 >> 8) & 255], 24)) ^ shift(iArr2[(this.C2 >> 16) & 255], 16)) ^ shift(iArr2[(this.C3 >> 24) & 255], 8)) ^ iArr[i][0];
            int iShift2 = (((iArr2[this.C1 & 255] ^ shift(iArr2[(this.C2 >> 8) & 255], 24)) ^ shift(iArr2[(this.C3 >> 16) & 255], 16)) ^ shift(iArr2[(this.C0 >> 24) & 255], 8)) ^ iArr[i][1];
            int iShift3 = (((iArr2[this.C2 & 255] ^ shift(iArr2[(this.C3 >> 8) & 255], 24)) ^ shift(iArr2[(this.C0 >> 16) & 255], 16)) ^ shift(iArr2[(this.C1 >> 24) & 255], 8)) ^ iArr[i][2];
            int i2 = i + 1;
            int iShift4 = iArr[i][3] ^ (((iArr2[this.C3 & 255] ^ shift(iArr2[(this.C0 >> 8) & 255], 24)) ^ shift(iArr2[(this.C1 >> 16) & 255], 16)) ^ shift(iArr2[(this.C2 >> 24) & 255], 8));
            this.C0 = (((iArr2[iShift & 255] ^ shift(iArr2[(iShift2 >> 8) & 255], 24)) ^ shift(iArr2[(iShift3 >> 16) & 255], 16)) ^ shift(iArr2[(iShift4 >> 24) & 255], 8)) ^ iArr[i2][0];
            this.C1 = (((iArr2[iShift2 & 255] ^ shift(iArr2[(iShift3 >> 8) & 255], 24)) ^ shift(iArr2[(iShift4 >> 16) & 255], 16)) ^ shift(iArr2[(iShift >> 24) & 255], 8)) ^ iArr[i2][1];
            this.C2 = (((iArr2[iShift3 & 255] ^ shift(iArr2[(iShift4 >> 8) & 255], 24)) ^ shift(iArr2[(iShift >> 16) & 255], 16)) ^ shift(iArr2[(iShift2 >> 24) & 255], 8)) ^ iArr[i2][2];
            this.C3 = (((iArr2[iShift4 & 255] ^ shift(iArr2[(iShift >> 8) & 255], 24)) ^ shift(iArr2[(iShift2 >> 16) & 255], 16)) ^ shift(iArr2[(iShift3 >> 24) & 255], 8)) ^ iArr[i2][3];
            i = i2 + 1;
        }
        int[] iArr3 = T0;
        int iShift5 = (((iArr3[this.C0 & 255] ^ shift(iArr3[(this.C1 >> 8) & 255], 24)) ^ shift(iArr3[(this.C2 >> 16) & 255], 16)) ^ shift(iArr3[(this.C3 >> 24) & 255], 8)) ^ iArr[i][0];
        int iShift6 = (((iArr3[this.C1 & 255] ^ shift(iArr3[(this.C2 >> 8) & 255], 24)) ^ shift(iArr3[(this.C3 >> 16) & 255], 16)) ^ shift(iArr3[(this.C0 >> 24) & 255], 8)) ^ iArr[i][1];
        int iShift7 = (((iArr3[this.C2 & 255] ^ shift(iArr3[(this.C3 >> 8) & 255], 24)) ^ shift(iArr3[(this.C0 >> 16) & 255], 16)) ^ shift(iArr3[(this.C1 >> 24) & 255], 8)) ^ iArr[i][2];
        int i3 = i + 1;
        int iShift8 = iArr[i][3] ^ (shift(iArr3[(this.C2 >> 24) & 255], 8) ^ ((iArr3[this.C3 & 255] ^ shift(iArr3[(this.C0 >> 8) & 255], 24)) ^ shift(iArr3[(this.C1 >> 16) & 255], 16)));
        byte[] bArr = S;
        this.C0 = iArr[i3][0] ^ ((((bArr[iShift5 & 255] & EventUtils.CAR_AIR_KEY_NONE) ^ ((bArr[(iShift6 >> 8) & 255] & EventUtils.CAR_AIR_KEY_NONE) << 8)) ^ ((bArr[(iShift7 >> 16) & 255] & EventUtils.CAR_AIR_KEY_NONE) << 16)) ^ (bArr[(iShift8 >> 24) & 255] << 24));
        this.C1 = ((((bArr[iShift6 & 255] & EventUtils.CAR_AIR_KEY_NONE) ^ ((bArr[(iShift7 >> 8) & 255] & EventUtils.CAR_AIR_KEY_NONE) << 8)) ^ ((bArr[(iShift8 >> 16) & 255] & EventUtils.CAR_AIR_KEY_NONE) << 16)) ^ (bArr[(iShift5 >> 24) & 255] << 24)) ^ iArr[i3][1];
        this.C2 = ((((bArr[iShift7 & 255] & EventUtils.CAR_AIR_KEY_NONE) ^ ((bArr[(iShift8 >> 8) & 255] & EventUtils.CAR_AIR_KEY_NONE) << 8)) ^ ((bArr[(iShift5 >> 16) & 255] & EventUtils.CAR_AIR_KEY_NONE) << 16)) ^ (bArr[(iShift6 >> 24) & 255] << 24)) ^ iArr[i3][2];
        this.C3 = ((((bArr[iShift8 & 255] & EventUtils.CAR_AIR_KEY_NONE) ^ ((bArr[(iShift5 >> 8) & 255] & EventUtils.CAR_AIR_KEY_NONE) << 8)) ^ ((bArr[(iShift6 >> 16) & 255] & EventUtils.CAR_AIR_KEY_NONE) << 16)) ^ (bArr[(iShift7 >> 24) & 255] << 24)) ^ iArr[i3][3];
    }

    private int[][] generateWorkingKey(byte[] bArr) throws ZipException {
        int length = bArr.length / 4;
        if ((length != 4 && length != 6 && length != 8) || length * 4 != bArr.length) {
            throw new ZipException("invalid key length (not 128/192/256)");
        }
        int i = length + 6;
        this.rounds = i;
        int i2 = 0;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) int.class, i + 1, 4);
        int i3 = 0;
        while (i2 < bArr.length) {
            iArr[i3 >> 2][i3 & 3] = (bArr[i2] & EventUtils.CAR_AIR_KEY_NONE) | ((bArr[i2 + 1] & EventUtils.CAR_AIR_KEY_NONE) << 8) | ((bArr[i2 + 2] & EventUtils.CAR_AIR_KEY_NONE) << 16) | (bArr[i2 + 3] << 24);
            i2 += 4;
            i3++;
        }
        int i4 = (this.rounds + 1) << 2;
        for (int i5 = length; i5 < i4; i5++) {
            int i6 = i5 - 1;
            int iSubWord = iArr[i6 >> 2][i6 & 3];
            int i7 = i5 % length;
            if (i7 == 0) {
                iSubWord = subWord(shift(iSubWord, 8)) ^ rcon[(i5 / length) - 1];
            } else if (length > 6 && i7 == 4) {
                iSubWord = subWord(iSubWord);
            }
            int i8 = i5 - length;
            iArr[i5 >> 2][i5 & 3] = iSubWord ^ iArr[i8 >> 2][i8 & 3];
        }
        return iArr;
    }

    private void init(byte[] bArr) throws ZipException {
        this.workingKey = generateWorkingKey(bArr);
    }

    private int shift(int i, int i2) {
        return (i << (-i2)) | (i >>> i2);
    }

    private void stateIn(byte[] bArr, int i) {
        int i2 = i + 1;
        int i3 = bArr[i] & EventUtils.CAR_AIR_KEY_NONE;
        this.C0 = i3;
        int i4 = i2 + 1;
        int i5 = i3 | ((bArr[i2] & EventUtils.CAR_AIR_KEY_NONE) << 8);
        this.C0 = i5;
        int i6 = i4 + 1;
        int i7 = i5 | ((bArr[i4] & EventUtils.CAR_AIR_KEY_NONE) << 16);
        this.C0 = i7;
        int i8 = i6 + 1;
        this.C0 = i7 | (bArr[i6] << 24);
        int i9 = i8 + 1;
        int i10 = bArr[i8] & EventUtils.CAR_AIR_KEY_NONE;
        this.C1 = i10;
        int i11 = i9 + 1;
        int i12 = ((bArr[i9] & EventUtils.CAR_AIR_KEY_NONE) << 8) | i10;
        this.C1 = i12;
        int i13 = i11 + 1;
        int i14 = i12 | ((bArr[i11] & EventUtils.CAR_AIR_KEY_NONE) << 16);
        this.C1 = i14;
        int i15 = i13 + 1;
        this.C1 = i14 | (bArr[i13] << 24);
        int i16 = i15 + 1;
        int i17 = bArr[i15] & EventUtils.CAR_AIR_KEY_NONE;
        this.C2 = i17;
        int i18 = i16 + 1;
        int i19 = ((bArr[i16] & EventUtils.CAR_AIR_KEY_NONE) << 8) | i17;
        this.C2 = i19;
        int i20 = i18 + 1;
        int i21 = i19 | ((bArr[i18] & EventUtils.CAR_AIR_KEY_NONE) << 16);
        this.C2 = i21;
        int i22 = i20 + 1;
        this.C2 = i21 | (bArr[i20] << 24);
        int i23 = i22 + 1;
        int i24 = bArr[i22] & EventUtils.CAR_AIR_KEY_NONE;
        this.C3 = i24;
        int i25 = i23 + 1;
        int i26 = ((bArr[i23] & EventUtils.CAR_AIR_KEY_NONE) << 8) | i24;
        this.C3 = i26;
        int i27 = i26 | ((bArr[i25] & EventUtils.CAR_AIR_KEY_NONE) << 16);
        this.C3 = i27;
        this.C3 = (bArr[i25 + 1] << 24) | i27;
    }

    private void stateOut(byte[] bArr, int i) {
        int i2 = i + 1;
        int i3 = this.C0;
        bArr[i] = (byte) i3;
        int i4 = i2 + 1;
        bArr[i2] = (byte) (i3 >> 8);
        int i5 = i4 + 1;
        bArr[i4] = (byte) (i3 >> 16);
        int i6 = i5 + 1;
        bArr[i5] = (byte) (i3 >> 24);
        int i7 = i6 + 1;
        int i8 = this.C1;
        bArr[i6] = (byte) i8;
        int i9 = i7 + 1;
        bArr[i7] = (byte) (i8 >> 8);
        int i10 = i9 + 1;
        bArr[i9] = (byte) (i8 >> 16);
        int i11 = i10 + 1;
        bArr[i10] = (byte) (i8 >> 24);
        int i12 = i11 + 1;
        int i13 = this.C2;
        bArr[i11] = (byte) i13;
        int i14 = i12 + 1;
        bArr[i12] = (byte) (i13 >> 8);
        int i15 = i14 + 1;
        bArr[i14] = (byte) (i13 >> 16);
        int i16 = i15 + 1;
        bArr[i15] = (byte) (i13 >> 24);
        int i17 = i16 + 1;
        int i18 = this.C3;
        bArr[i16] = (byte) i18;
        int i19 = i17 + 1;
        bArr[i17] = (byte) (i18 >> 8);
        bArr[i19] = (byte) (i18 >> 16);
        bArr[i19 + 1] = (byte) (i18 >> 24);
    }

    private int subWord(int i) {
        byte[] bArr = S;
        return (bArr[(i >> 24) & 255] << 24) | (bArr[i & 255] & EventUtils.CAR_AIR_KEY_NONE) | ((bArr[(i >> 8) & 255] & EventUtils.CAR_AIR_KEY_NONE) << 8) | ((bArr[(i >> 16) & 255] & EventUtils.CAR_AIR_KEY_NONE) << 16);
    }

    public int processBlock(byte[] bArr, int i, byte[] bArr2, int i2) throws ZipException {
        if (this.workingKey == null) {
            throw new ZipException("AES engine not initialised");
        }
        if (i + 16 > bArr.length) {
            throw new ZipException("input buffer too short");
        }
        if (i2 + 16 > bArr2.length) {
            throw new ZipException("output buffer too short");
        }
        stateIn(bArr, i);
        encryptBlock(this.workingKey);
        stateOut(bArr2, i2);
        return 16;
    }

    public int processBlock(byte[] bArr, byte[] bArr2) throws ZipException {
        return processBlock(bArr, 0, bArr2, 0);
    }
}
