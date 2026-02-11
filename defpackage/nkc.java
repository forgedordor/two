package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Pair;
import android.util.SparseArray;
import android.view.Surface;
import androidx.car.app.hardware.common.CarZone;
import androidx.car.app.hardware.info.EnergyProfile;
import androidx.car.app.navigation.model.Maneuver;
import com.android.vcard.VCardConfig;
import com.android.vcard.VCardConstants;
import com.google.android.ims.rcsservice.businessinfo.BusinessInfoDatabaseConstants;
import com.sun.jna.Function;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.PriorityQueue;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class nkc extends ncn implements nlb {
    private static final int[] l = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    private static boolean w;
    private static boolean x;
    private final nls A;
    private final int B;
    private final boolean C;
    private final nlc D;
    private final nla E;
    private final long F;
    private final PriorityQueue G;
    private nkb H;
    private boolean I;
    private boolean J;
    private nlx K;
    private boolean L;
    private int M;
    private List N;
    private nke O;
    private mft P;
    private boolean Q;
    private int R;
    private int S;
    private long T;
    private int U;
    private int V;
    private int W;
    private long X;
    private int Y;
    private long Z;
    private mde aa;
    private int ab;
    private int ac;
    private nkz ad;
    private long ae;
    private long af;
    private boolean ag;
    private boolean ah;
    private int ai;
    public Surface j;
    public mde k;
    private final Context y;
    private final boolean z;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public nkc(nka nkaVar) {
        super(2, nkaVar.d, nkaVar.c, 30.0f);
        Context applicationContext = nkaVar.a.getApplicationContext();
        this.y = applicationContext;
        this.B = nkaVar.g;
        this.K = null;
        this.A = new nls(nkaVar.f, nkaVar.i);
        this.z = this.K == null;
        this.D = new nlc(applicationContext, this, nkaVar.e);
        this.E = new nla();
        this.C = "NVIDIA".equals(Build.MANUFACTURER);
        this.P = mft.a;
        this.R = 1;
        this.S = 0;
        this.k = mde.a;
        this.ac = 0;
        this.aa = null;
        this.ab = -1000;
        this.ae = -9223372036854775807L;
        this.af = -9223372036854775807L;
        this.G = new PriorityQueue();
        long j = nkaVar.h;
        this.F = j != -9223372036854775807L ? -j : -9223372036854775807L;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int aB(nci nciVar, mau mauVar) throws NumberFormatException {
        int i = mauVar.v;
        int i2 = mauVar.w;
        if (i != -1 && i2 != -1) {
            String str = mauVar.o;
            mee.f(str);
            char c = 1;
            int i3 = 2;
            if ("video/dolby-vision".equals(str)) {
                int i4 = ncy.a;
                Pair pairA = mek.a(mauVar);
                if (pairA == null) {
                    str = "video/hevc";
                } else {
                    int iIntValue = ((Integer) pairA.first).intValue();
                    if (iIntValue == 512 || iIntValue == 1 || iIntValue == 2) {
                        str = "video/avc";
                    } else if (iIntValue == 1024) {
                        str = "video/av01";
                    }
                }
            }
            switch (str.hashCode()) {
                case -1664118616:
                    if (!str.equals("video/3gpp")) {
                        c = 65535;
                        break;
                    } else {
                        c = 0;
                        break;
                    }
                case -1662735862:
                    if (str.equals("video/av01")) {
                        c = 2;
                        break;
                    }
                    break;
                case -1662541442:
                    if (str.equals("video/hevc")) {
                        c = 4;
                        break;
                    }
                    break;
                case 1187890754:
                    if (!str.equals("video/mp4v-es")) {
                    }
                    break;
                case 1331836730:
                    if (str.equals("video/avc")) {
                        c = 5;
                        break;
                    }
                    break;
                case 1599127256:
                    if (str.equals("video/x-vnd.on2.vp8")) {
                        c = 3;
                        break;
                    }
                    break;
                case 1599127257:
                    if (str.equals("video/x-vnd.on2.vp9")) {
                        c = 6;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                case 1:
                case 2:
                case 3:
                    return aN(i * i2, i3);
                case 4:
                    return Math.max(2097152, aN(i * i2, 2));
                case 5:
                    if (!"BRAVIA 4K 2015".equals(Build.MODEL) && (!"Amazon".equals(Build.MANUFACTURER) || (!"KFSOWI".equals(Build.MODEL) && (!"AFTS".equals(Build.MODEL) || !nciVar.f)))) {
                        return aN(mgb.c(i, 16) * mgb.c(i2, 16) * 256, 2);
                    }
                    break;
                case 6:
                    i3 = 4;
                    return aN(i * i2, i3);
            }
        }
        return -1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected static int aC(nci nciVar, mau mauVar) {
        int i = mauVar.p;
        if (i == -1) {
            return aB(nciVar, mauVar);
        }
        List list = mauVar.r;
        int size = list.size();
        int length = 0;
        for (int i2 = 0; i2 < size; i2++) {
            length += ((byte[]) list.get(i2)).length;
        }
        return i + length;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007e A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0081 A[Catch: all -> 0x07aa, TRY_ENTER, TryCatch #0 {, blocks: (B:7:0x000d, B:9:0x0011, B:11:0x001f, B:514:0x07a2, B:42:0x0081, B:44:0x0087, B:47:0x0092, B:80:0x00fd, B:82:0x0103, B:507:0x078c, B:515:0x07a6), top: B:521:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:505:0x0788  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected static final boolean aH(String str) {
        boolean z;
        boolean z2;
        boolean z3 = false;
        if (str.startsWith("OMX.google")) {
            return false;
        }
        synchronized (nkc.class) {
            if (!w) {
                char c = 28;
                if (Build.VERSION.SDK_INT <= 28) {
                    String str2 = Build.DEVICE;
                    switch (str2.hashCode()) {
                        case -1339091551:
                            if (!str2.equals("dangal")) {
                                z2 = -1;
                                break;
                            } else {
                                z2 = true;
                                break;
                            }
                        case -1220081023:
                            if (str2.equals("dangalFHD")) {
                                z2 = 3;
                                break;
                            }
                            break;
                        case -1220066608:
                            if (str2.equals("dangalUHD")) {
                                z2 = 2;
                                break;
                            }
                            break;
                        case -1012436106:
                            if (str2.equals("oneday")) {
                                z2 = 7;
                                break;
                            }
                            break;
                        case -760312546:
                            if (str2.equals("aquaman")) {
                                z2 = false;
                                break;
                            }
                            break;
                        case -64886864:
                            if (str2.equals("magnolia")) {
                                z2 = 4;
                                break;
                            }
                            break;
                        case 3415681:
                            if (str2.equals("once")) {
                                z2 = 6;
                                break;
                            }
                            break;
                        case 825323514:
                            if (str2.equals("machuca")) {
                                z2 = 5;
                                break;
                            }
                            break;
                    }
                    switch (z2) {
                        default:
                            if (Build.VERSION.SDK_INT > 27 || !"HWEML".equals(Build.DEVICE)) {
                                String str3 = Build.MODEL;
                                switch (str3.hashCode()) {
                                    case -349662828:
                                        if (!str3.equals("AFTJMST12")) {
                                            z = -1;
                                            break;
                                        } else {
                                            z = 6;
                                            break;
                                        }
                                    case -321033677:
                                        if (str3.equals("AFTKMST12")) {
                                            z = 7;
                                            break;
                                        }
                                        break;
                                    case 2006354:
                                        if (str3.equals("AFTA")) {
                                            z = false;
                                            break;
                                        }
                                        break;
                                    case 2006367:
                                        if (str3.equals("AFTN")) {
                                            z = true;
                                            break;
                                        }
                                        break;
                                    case 2006371:
                                        if (str3.equals("AFTR")) {
                                            z = 2;
                                            break;
                                        }
                                        break;
                                    case 1785421873:
                                        if (str3.equals("AFTEU011")) {
                                            z = 3;
                                            break;
                                        }
                                        break;
                                    case 1785421876:
                                        if (str3.equals("AFTEU014")) {
                                            z = 4;
                                            break;
                                        }
                                        break;
                                    case 1798172390:
                                        if (str3.equals("AFTSO001")) {
                                            z = 8;
                                            break;
                                        }
                                        break;
                                    case 2119412532:
                                        if (str3.equals("AFTEUFF014")) {
                                            z = 5;
                                            break;
                                        }
                                        break;
                                }
                                switch (z) {
                                    default:
                                        if (Build.VERSION.SDK_INT <= 26) {
                                            String str4 = Build.DEVICE;
                                            switch (str4.hashCode()) {
                                                case -2144781245:
                                                    if (!str4.equals("GIONEE_SWW1609")) {
                                                        c = 65535;
                                                        break;
                                                    } else {
                                                        c = '6';
                                                        break;
                                                    }
                                                case -2144781185:
                                                    if (str4.equals("GIONEE_SWW1627")) {
                                                        c = '7';
                                                        break;
                                                    }
                                                    break;
                                                case -2144781160:
                                                    if (str4.equals("GIONEE_SWW1631")) {
                                                        c = '8';
                                                        break;
                                                    }
                                                    break;
                                                case -2097309513:
                                                    if (str4.equals("K50a40")) {
                                                        c = 'J';
                                                        break;
                                                    }
                                                    break;
                                                case -2022874474:
                                                    if (str4.equals("CP8676_I02")) {
                                                        c = 22;
                                                        break;
                                                    }
                                                    break;
                                                case -1978993182:
                                                    if (str4.equals("NX541J")) {
                                                        c = 'Y';
                                                        break;
                                                    }
                                                    break;
                                                case -1978990237:
                                                    if (str4.equals("NX573J")) {
                                                        c = 'Z';
                                                        break;
                                                    }
                                                    break;
                                                case -1936688988:
                                                    if (str4.equals("PGN528")) {
                                                        c = 'e';
                                                        break;
                                                    }
                                                    break;
                                                case -1936688066:
                                                    if (str4.equals("PGN610")) {
                                                        c = 'f';
                                                        break;
                                                    }
                                                    break;
                                                case -1936688065:
                                                    if (str4.equals("PGN611")) {
                                                        c = 'g';
                                                        break;
                                                    }
                                                    break;
                                                case -1931988508:
                                                    if (str4.equals("AquaPowerM")) {
                                                        c = '\r';
                                                        break;
                                                    }
                                                    break;
                                                case -1885099851:
                                                    if (str4.equals("RAIJIN")) {
                                                        c = 't';
                                                        break;
                                                    }
                                                    break;
                                                case -1696512866:
                                                    if (str4.equals("XT1663")) {
                                                        c = 137;
                                                        break;
                                                    }
                                                    break;
                                                case -1680025915:
                                                    if (str4.equals("ComioS1")) {
                                                        c = 21;
                                                        break;
                                                    }
                                                    break;
                                                case -1615810839:
                                                    if (str4.equals("Phantom6")) {
                                                        c = 'h';
                                                        break;
                                                    }
                                                    break;
                                                case -1600724499:
                                                    if (str4.equals("pacificrim")) {
                                                        c = '_';
                                                        break;
                                                    }
                                                    break;
                                                case -1554255044:
                                                    if (str4.equals("vernee_M5")) {
                                                        c = 130;
                                                        break;
                                                    }
                                                    break;
                                                case -1481772737:
                                                    if (str4.equals("panell_dl")) {
                                                        c = 'a';
                                                        break;
                                                    }
                                                    break;
                                                case -1481772730:
                                                    if (str4.equals("panell_ds")) {
                                                        c = 'b';
                                                        break;
                                                    }
                                                    break;
                                                case -1481772729:
                                                    if (str4.equals("panell_dt")) {
                                                        c = 'c';
                                                        break;
                                                    }
                                                    break;
                                                case -1320080169:
                                                    if (str4.equals("GiONEE_GBL7319")) {
                                                        c = '4';
                                                        break;
                                                    }
                                                    break;
                                                case -1217592143:
                                                    if (str4.equals("BRAVIA_ATV2")) {
                                                        c = 18;
                                                        break;
                                                    }
                                                    break;
                                                case -1180384755:
                                                    if (str4.equals("iris60")) {
                                                        c = 'F';
                                                        break;
                                                    }
                                                    break;
                                                case -1139198265:
                                                    if (str4.equals("Slate_Pro")) {
                                                        c = 'v';
                                                        break;
                                                    }
                                                    break;
                                                case -1052835013:
                                                    if (str4.equals("namath")) {
                                                        c = 'W';
                                                        break;
                                                    }
                                                    break;
                                                case -993250464:
                                                    if (str4.equals("A10-70F")) {
                                                        c = 5;
                                                        break;
                                                    }
                                                    break;
                                                case -993250458:
                                                    if (str4.equals("A10-70L")) {
                                                        c = 6;
                                                        break;
                                                    }
                                                    break;
                                                case -965403638:
                                                    if (str4.equals("s905x018")) {
                                                        c = 'x';
                                                        break;
                                                    }
                                                    break;
                                                case -958336948:
                                                    if (str4.equals("ELUGA_Ray_X")) {
                                                        c = '\"';
                                                        break;
                                                    }
                                                    break;
                                                case -879245230:
                                                    if (str4.equals("tcl_eu")) {
                                                        c = '~';
                                                        break;
                                                    }
                                                    break;
                                                case -842500323:
                                                    if (str4.equals("nicklaus_f")) {
                                                        c = 'X';
                                                        break;
                                                    }
                                                    break;
                                                case -821392978:
                                                    if (str4.equals("A7000-a")) {
                                                        c = '\t';
                                                        break;
                                                    }
                                                    break;
                                                case -797483286:
                                                    if (str4.equals("SVP-DTV15")) {
                                                        c = 'w';
                                                        break;
                                                    }
                                                    break;
                                                case -794946968:
                                                    if (str4.equals("watson")) {
                                                        c = 131;
                                                        break;
                                                    }
                                                    break;
                                                case -788334647:
                                                    if (str4.equals("whyred")) {
                                                        c = 132;
                                                        break;
                                                    }
                                                    break;
                                                case -782144577:
                                                    if (str4.equals("OnePlus5T")) {
                                                        c = '[';
                                                        break;
                                                    }
                                                    break;
                                                case -575125681:
                                                    if (str4.equals("GiONEE_CBL7513")) {
                                                        c = '3';
                                                        break;
                                                    }
                                                    break;
                                                case -521118391:
                                                    if (str4.equals("GIONEE_GBL7360")) {
                                                        c = '5';
                                                        break;
                                                    }
                                                    break;
                                                case -430914369:
                                                    if (str4.equals("Pixi4-7_3G")) {
                                                        c = 'i';
                                                        break;
                                                    }
                                                    break;
                                                case -290434366:
                                                    if (str4.equals("taido_row")) {
                                                        c = 'y';
                                                        break;
                                                    }
                                                    break;
                                                case -282781963:
                                                    if (str4.equals("BLACK-1X")) {
                                                        c = 17;
                                                        break;
                                                    }
                                                    break;
                                                case -277133239:
                                                    if (str4.equals("Z12_PRO")) {
                                                        c = 138;
                                                        break;
                                                    }
                                                    break;
                                                case -173639913:
                                                    if (str4.equals("ELUGA_A3_Pro")) {
                                                        c = 31;
                                                        break;
                                                    }
                                                    break;
                                                case -56598463:
                                                    if (str4.equals("woods_fn")) {
                                                        c = 134;
                                                        break;
                                                    }
                                                    break;
                                                case 2126:
                                                    if (str4.equals("C1")) {
                                                        c = 20;
                                                        break;
                                                    }
                                                    break;
                                                case 2564:
                                                    if (str4.equals("Q5")) {
                                                        c = 'q';
                                                        break;
                                                    }
                                                    break;
                                                case 2715:
                                                    if (str4.equals("V1")) {
                                                        c = 127;
                                                        break;
                                                    }
                                                    break;
                                                case 2719:
                                                    if (str4.equals("V5")) {
                                                        c = 129;
                                                        break;
                                                    }
                                                    break;
                                                case 3091:
                                                    if (str4.equals("b5")) {
                                                        c = 16;
                                                        break;
                                                    }
                                                    break;
                                                case 3483:
                                                    if (str4.equals("mh")) {
                                                        c = 'T';
                                                        break;
                                                    }
                                                    break;
                                                case 73405:
                                                    if (str4.equals("JGZ")) {
                                                        c = 'I';
                                                        break;
                                                    }
                                                    break;
                                                case 75537:
                                                    if (str4.equals("M04")) {
                                                        c = 'O';
                                                        break;
                                                    }
                                                    break;
                                                case 75739:
                                                    if (str4.equals("M5c")) {
                                                        c = 'P';
                                                        break;
                                                    }
                                                    break;
                                                case 76779:
                                                    if (str4.equals("MX6")) {
                                                        c = 'V';
                                                        break;
                                                    }
                                                    break;
                                                case 78669:
                                                    if (str4.equals("P85")) {
                                                        c = '^';
                                                        break;
                                                    }
                                                    break;
                                                case 79305:
                                                    if (str4.equals("PLE")) {
                                                        c = 'k';
                                                        break;
                                                    }
                                                    break;
                                                case 80618:
                                                    if (str4.equals("QX1")) {
                                                        c = 's';
                                                        break;
                                                    }
                                                    break;
                                                case 88274:
                                                    if (str4.equals("Z80")) {
                                                        c = 139;
                                                        break;
                                                    }
                                                    break;
                                                case 98846:
                                                    if (str4.equals("cv1")) {
                                                        c = 26;
                                                        break;
                                                    }
                                                    break;
                                                case 98848:
                                                    if (str4.equals("cv3")) {
                                                        c = 27;
                                                        break;
                                                    }
                                                    break;
                                                case 99329:
                                                    if (!str4.equals("deb")) {
                                                    }
                                                    break;
                                                case 101481:
                                                    if (str4.equals("flo")) {
                                                        c = '1';
                                                        break;
                                                    }
                                                    break;
                                                case 1513190:
                                                    if (str4.equals("1601")) {
                                                        c = 0;
                                                        break;
                                                    }
                                                    break;
                                                case 1514184:
                                                    if (str4.equals("1713")) {
                                                        c = 1;
                                                        break;
                                                    }
                                                    break;
                                                case 1514185:
                                                    if (str4.equals("1714")) {
                                                        c = 2;
                                                        break;
                                                    }
                                                    break;
                                                case 2133089:
                                                    if (str4.equals("F01H")) {
                                                        c = '$';
                                                        break;
                                                    }
                                                    break;
                                                case 2133091:
                                                    if (str4.equals("F01J")) {
                                                        c = '%';
                                                        break;
                                                    }
                                                    break;
                                                case 2133120:
                                                    if (str4.equals("F02H")) {
                                                        c = '&';
                                                        break;
                                                    }
                                                    break;
                                                case 2133151:
                                                    if (str4.equals("F03H")) {
                                                        c = '\'';
                                                        break;
                                                    }
                                                    break;
                                                case 2133182:
                                                    if (str4.equals("F04H")) {
                                                        c = '(';
                                                        break;
                                                    }
                                                    break;
                                                case 2133184:
                                                    if (str4.equals("F04J")) {
                                                        c = ')';
                                                        break;
                                                    }
                                                    break;
                                                case 2436959:
                                                    if (str4.equals("P681")) {
                                                        c = ']';
                                                        break;
                                                    }
                                                    break;
                                                case 2463773:
                                                    if (str4.equals("Q350")) {
                                                        c = 'm';
                                                        break;
                                                    }
                                                    break;
                                                case 2464648:
                                                    if (str4.equals("Q427")) {
                                                        c = 'o';
                                                        break;
                                                    }
                                                    break;
                                                case 2689555:
                                                    if (str4.equals("XE2X")) {
                                                        c = 136;
                                                        break;
                                                    }
                                                    break;
                                                case 3154429:
                                                    if (str4.equals("fugu")) {
                                                        c = '2';
                                                        break;
                                                    }
                                                    break;
                                                case 3284551:
                                                    if (str4.equals("kate")) {
                                                        c = 'K';
                                                        break;
                                                    }
                                                    break;
                                                case 3351335:
                                                    if (str4.equals("mido")) {
                                                        c = 'U';
                                                        break;
                                                    }
                                                    break;
                                                case 3386211:
                                                    if (str4.equals("p212")) {
                                                        c = '\\';
                                                        break;
                                                    }
                                                    break;
                                                case 41325051:
                                                    if (str4.equals("MEIZU_M5")) {
                                                        c = 'S';
                                                        break;
                                                    }
                                                    break;
                                                case 51349633:
                                                    if (str4.equals("601LV")) {
                                                        c = 3;
                                                        break;
                                                    }
                                                    break;
                                                case 51350594:
                                                    if (str4.equals("602LV")) {
                                                        c = 4;
                                                        break;
                                                    }
                                                    break;
                                                case 55178625:
                                                    if (str4.equals("Aura_Note_2")) {
                                                        c = 15;
                                                        break;
                                                    }
                                                    break;
                                                case 61542055:
                                                    if (str4.equals("A1601")) {
                                                        c = 7;
                                                        break;
                                                    }
                                                    break;
                                                case 65355429:
                                                    if (str4.equals("E5643")) {
                                                        c = 30;
                                                        break;
                                                    }
                                                    break;
                                                case 66214468:
                                                    if (str4.equals("F3111")) {
                                                        c = '*';
                                                        break;
                                                    }
                                                    break;
                                                case 66214470:
                                                    if (str4.equals("F3113")) {
                                                        c = '+';
                                                        break;
                                                    }
                                                    break;
                                                case 66214473:
                                                    if (str4.equals("F3116")) {
                                                        c = ',';
                                                        break;
                                                    }
                                                    break;
                                                case 66215429:
                                                    if (str4.equals("F3211")) {
                                                        c = '-';
                                                        break;
                                                    }
                                                    break;
                                                case 66215431:
                                                    if (str4.equals("F3213")) {
                                                        c = '.';
                                                        break;
                                                    }
                                                    break;
                                                case 66215433:
                                                    if (str4.equals("F3215")) {
                                                        c = '/';
                                                        break;
                                                    }
                                                    break;
                                                case 66216390:
                                                    if (str4.equals("F3311")) {
                                                        c = '0';
                                                        break;
                                                    }
                                                    break;
                                                case 76402249:
                                                    if (str4.equals("PRO7S")) {
                                                        c = 'l';
                                                        break;
                                                    }
                                                    break;
                                                case 76404105:
                                                    if (str4.equals("Q4260")) {
                                                        c = 'n';
                                                        break;
                                                    }
                                                    break;
                                                case 76404911:
                                                    if (str4.equals("Q4310")) {
                                                        c = 'p';
                                                        break;
                                                    }
                                                    break;
                                                case 80963634:
                                                    if (str4.equals("V23GB")) {
                                                        c = 128;
                                                        break;
                                                    }
                                                    break;
                                                case 82882791:
                                                    if (str4.equals("X3_HK")) {
                                                        c = 135;
                                                        break;
                                                    }
                                                    break;
                                                case 98715550:
                                                    if (str4.equals("i9031")) {
                                                        c = 'C';
                                                        break;
                                                    }
                                                    break;
                                                case 101370885:
                                                    if (str4.equals("l5460")) {
                                                        c = 'L';
                                                        break;
                                                    }
                                                    break;
                                                case 102844228:
                                                    if (str4.equals("le_x6")) {
                                                        c = 'M';
                                                        break;
                                                    }
                                                    break;
                                                case 165221241:
                                                    if (str4.equals("A2016a40")) {
                                                        c = '\b';
                                                        break;
                                                    }
                                                    break;
                                                case 182191441:
                                                    if (str4.equals("CPY83_I00")) {
                                                        c = 25;
                                                        break;
                                                    }
                                                    break;
                                                case 245388979:
                                                    if (str4.equals("marino_f")) {
                                                        c = 'R';
                                                        break;
                                                    }
                                                    break;
                                                case 287431619:
                                                    if (str4.equals("griffin")) {
                                                        c = '<';
                                                        break;
                                                    }
                                                    break;
                                                case 307593612:
                                                    if (str4.equals("A7010a48")) {
                                                        c = 11;
                                                        break;
                                                    }
                                                    break;
                                                case 308517133:
                                                    if (str4.equals("A7020a48")) {
                                                        c = '\f';
                                                        break;
                                                    }
                                                    break;
                                                case 316215098:
                                                    if (str4.equals("TB3-730F")) {
                                                        c = 'z';
                                                        break;
                                                    }
                                                    break;
                                                case 316215116:
                                                    if (str4.equals("TB3-730X")) {
                                                        c = '{';
                                                        break;
                                                    }
                                                    break;
                                                case 316246811:
                                                    if (str4.equals("TB3-850F")) {
                                                        c = '|';
                                                        break;
                                                    }
                                                    break;
                                                case 316246818:
                                                    if (str4.equals("TB3-850M")) {
                                                        c = '}';
                                                        break;
                                                    }
                                                    break;
                                                case 407160593:
                                                    if (str4.equals("Pixi5-10_4G")) {
                                                        c = 'j';
                                                        break;
                                                    }
                                                    break;
                                                case 507412548:
                                                    if (str4.equals("QM16XE_U")) {
                                                        c = 'r';
                                                        break;
                                                    }
                                                    break;
                                                case 793982701:
                                                    if (str4.equals("GIONEE_WBL5708")) {
                                                        c = '9';
                                                        break;
                                                    }
                                                    break;
                                                case 794038622:
                                                    if (str4.equals("GIONEE_WBL7365")) {
                                                        c = ':';
                                                        break;
                                                    }
                                                    break;
                                                case 794040393:
                                                    if (str4.equals("GIONEE_WBL7519")) {
                                                        c = ';';
                                                        break;
                                                    }
                                                    break;
                                                case 835649806:
                                                    if (str4.equals("manning")) {
                                                        c = 'Q';
                                                        break;
                                                    }
                                                    break;
                                                case 917340916:
                                                    if (str4.equals("A7000plus")) {
                                                        c = '\n';
                                                        break;
                                                    }
                                                    break;
                                                case 958008161:
                                                    if (str4.equals("j2xlteins")) {
                                                        c = 'H';
                                                        break;
                                                    }
                                                    break;
                                                case 1060579533:
                                                    if (str4.equals("panell_d")) {
                                                        c = '`';
                                                        break;
                                                    }
                                                    break;
                                                case 1150207623:
                                                    if (str4.equals("LS-5017")) {
                                                        c = 'N';
                                                        break;
                                                    }
                                                    break;
                                                case 1176899427:
                                                    if (str4.equals("itel_S41")) {
                                                        c = 'G';
                                                        break;
                                                    }
                                                    break;
                                                case 1280332038:
                                                    if (str4.equals("hwALE-H")) {
                                                        c = '>';
                                                        break;
                                                    }
                                                    break;
                                                case 1306947716:
                                                    if (str4.equals("EverStar_S")) {
                                                        c = '#';
                                                        break;
                                                    }
                                                    break;
                                                case 1349174697:
                                                    if (str4.equals("htc_e56ml_dtul")) {
                                                        c = '=';
                                                        break;
                                                    }
                                                    break;
                                                case 1522194893:
                                                    if (str4.equals("woods_f")) {
                                                        c = 133;
                                                        break;
                                                    }
                                                    break;
                                                case 1691543273:
                                                    if (str4.equals("CPH1609")) {
                                                        c = 23;
                                                        break;
                                                    }
                                                    break;
                                                case 1691544261:
                                                    if (str4.equals("CPH1715")) {
                                                        c = 24;
                                                        break;
                                                    }
                                                    break;
                                                case 1709443163:
                                                    if (str4.equals("iball8735_9806")) {
                                                        c = 'D';
                                                        break;
                                                    }
                                                    break;
                                                case 1865889110:
                                                    if (str4.equals("santoni")) {
                                                        c = 'u';
                                                        break;
                                                    }
                                                    break;
                                                case 1906253259:
                                                    if (str4.equals("PB2-670M")) {
                                                        c = 'd';
                                                        break;
                                                    }
                                                    break;
                                                case 1977196784:
                                                    if (str4.equals("Infinix-X572")) {
                                                        c = 'E';
                                                        break;
                                                    }
                                                    break;
                                                case 2006372676:
                                                    if (str4.equals("BRAVIA_ATV3_4K")) {
                                                        c = 19;
                                                        break;
                                                    }
                                                    break;
                                                case 2019281702:
                                                    if (str4.equals("DM-01K")) {
                                                        c = 29;
                                                        break;
                                                    }
                                                    break;
                                                case 2029784656:
                                                    if (str4.equals("HWBLN-H")) {
                                                        c = '?';
                                                        break;
                                                    }
                                                    break;
                                                case 2030379515:
                                                    if (str4.equals("HWCAM-H")) {
                                                        c = '@';
                                                        break;
                                                    }
                                                    break;
                                                case 2033393791:
                                                    if (str4.equals("ASUS_X00AD_2")) {
                                                        c = 14;
                                                        break;
                                                    }
                                                    break;
                                                case 2047190025:
                                                    if (str4.equals("ELUGA_Note")) {
                                                        c = ' ';
                                                        break;
                                                    }
                                                    break;
                                                case 2047252157:
                                                    if (str4.equals("ELUGA_Prim")) {
                                                        c = '!';
                                                        break;
                                                    }
                                                    break;
                                                case 2048319463:
                                                    if (str4.equals("HWVNS-H")) {
                                                        c = 'A';
                                                        break;
                                                    }
                                                    break;
                                                case 2048855701:
                                                    if (str4.equals("HWWAS-H")) {
                                                        c = 'B';
                                                        break;
                                                    }
                                                    break;
                                            }
                                            switch (c) {
                                                default:
                                                    String str5 = Build.MODEL;
                                                    if (str5.hashCode() == -594534941 && str5.equals("JSN-L21")) {
                                                    }
                                                    break;
                                                case 0:
                                                case 1:
                                                case 2:
                                                case 3:
                                                case 4:
                                                case 5:
                                                case 6:
                                                case 7:
                                                case '\b':
                                                case '\t':
                                                case '\n':
                                                case 11:
                                                case '\f':
                                                case '\r':
                                                case 14:
                                                case 15:
                                                case 16:
                                                case 17:
                                                case 18:
                                                case 19:
                                                case 20:
                                                case 21:
                                                case 22:
                                                case 23:
                                                case 24:
                                                case 25:
                                                case 26:
                                                case 27:
                                                case 28:
                                                case 29:
                                                case 30:
                                                case 31:
                                                case ' ':
                                                case '!':
                                                case '\"':
                                                case '#':
                                                case '$':
                                                case '%':
                                                case '&':
                                                case Maneuver.TYPE_DESTINATION /* 39 */:
                                                case '(':
                                                case ')':
                                                case '*':
                                                case '+':
                                                case ',':
                                                case '-':
                                                case '.':
                                                case '/':
                                                case '0':
                                                case Maneuver.TYPE_FERRY_TRAIN_LEFT /* 49 */:
                                                case '2':
                                                case '3':
                                                case '4':
                                                case '5':
                                                case '6':
                                                case '7':
                                                case '8':
                                                case '9':
                                                case ':':
                                                case ';':
                                                case '<':
                                                case '=':
                                                case '>':
                                                case Function.ALT_CONVENTION /* 63 */:
                                                case '@':
                                                case 'A':
                                                case 'B':
                                                case 'C':
                                                case 'D':
                                                case 'E':
                                                case 'F':
                                                case 'G':
                                                case 'H':
                                                case 'I':
                                                case 'J':
                                                case 'K':
                                                case 'L':
                                                case 'M':
                                                case 'N':
                                                case 'O':
                                                case CarZone.CAR_ZONE_COLUMN_DRIVER /* 80 */:
                                                case 'Q':
                                                case 'R':
                                                case 'S':
                                                case 'T':
                                                case 'U':
                                                case 'V':
                                                case 'W':
                                                case 'X':
                                                case 'Y':
                                                case 'Z':
                                                case '[':
                                                case '\\':
                                                case ']':
                                                case '^':
                                                case '_':
                                                case CarZone.CAR_ZONE_COLUMN_PASSENGER /* 96 */:
                                                case 'a':
                                                case 'b':
                                                case 'c':
                                                case VCardConstants.DEFAULT_PREF /* 100 */:
                                                case EnergyProfile.EVCONNECTOR_TYPE_OTHER /* 101 */:
                                                case 'f':
                                                case 'g':
                                                case 'h':
                                                case 'i':
                                                case 'j':
                                                case 'k':
                                                case 'l':
                                                case 'm':
                                                case 'n':
                                                case 'o':
                                                case 'p':
                                                case 'q':
                                                case 'r':
                                                case 's':
                                                case 't':
                                                case 'u':
                                                case 'v':
                                                case 'w':
                                                case 'x':
                                                case 'y':
                                                case 'z':
                                                case '{':
                                                case '|':
                                                case '}':
                                                case '~':
                                                case 127:
                                                case 128:
                                                case 129:
                                                case 130:
                                                case 131:
                                                case 132:
                                                case 133:
                                                case 134:
                                                case 135:
                                                case 136:
                                                case 137:
                                                case 138:
                                                case 139:
                                                    z3 = true;
                                                    break;
                                            }
                                        }
                                        break;
                                    case false:
                                    case true:
                                    case true:
                                    case true:
                                    case true:
                                    case true:
                                    case true:
                                    case true:
                                    case true:
                                        break;
                                }
                            }
                            break;
                        case false:
                        case true:
                        case true:
                        case true:
                        case true:
                        case true:
                        case true:
                        case true:
                            break;
                    }
                    x = z3;
                    w = true;
                }
            }
        }
        return x;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected static final boolean aK(nci nciVar) {
        return Build.VERSION.SDK_INT >= 35 && nciVar.h;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected static final boolean aM(nci nciVar) {
        if (aH(nciVar.a)) {
            return false;
        }
        return !nciVar.f || nke.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static int aN(int i, int i2) {
        return (i * 3) / (i2 + i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Surface aO(nci nciVar) {
        nlx nlxVar = this.K;
        if (nlxVar != null) {
            return nlxVar.a();
        }
        Surface surface = this.j;
        if (surface != null) {
            return surface;
        }
        if (aK(nciVar)) {
            return null;
        }
        mee.c(aM(nciVar));
        nke nkeVar = this.O;
        if (nkeVar != null) {
            if (nkeVar.b != nciVar.f) {
                aT();
            }
        }
        if (this.O == null) {
            boolean z = nciVar.f;
            boolean z2 = false;
            mee.c(!z || nke.a());
            nkd nkdVar = new nkd();
            int i = z ? nke.a : 0;
            nkdVar.start();
            nkdVar.b = new Handler(nkdVar.getLooper(), nkdVar);
            nkdVar.a = new meq(nkdVar.b);
            synchronized (nkdVar) {
                nkdVar.b.obtainMessage(1, i, 0).sendToTarget();
                while (nkdVar.e == null && nkdVar.d == null && nkdVar.c == null) {
                    try {
                        nkdVar.wait();
                    } catch (InterruptedException unused) {
                        z2 = true;
                    }
                }
            }
            if (z2) {
                Thread.currentThread().interrupt();
            }
            RuntimeException runtimeException = nkdVar.d;
            if (runtimeException != null) {
                throw runtimeException;
            }
            Error error = nkdVar.c;
            if (error != null) {
                throw error;
            }
            nke nkeVar2 = nkdVar.e;
            mee.f(nkeVar2);
            this.O = nkeVar2;
        }
        return this.O;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static List aP(Context context, ncp ncpVar, mau mauVar, boolean z, boolean z2) {
        String str = mauVar.o;
        if (str == null) {
            int i = ekgb.d;
            return ekoe.a;
        }
        if ("video/dolby-vision".equals(str) && !njz.a(context)) {
            List listF = ncy.f(mauVar, z, z2);
            if (!listF.isEmpty()) {
                return listF;
            }
        }
        return ncy.g(mauVar, z, z2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void aQ() {
        if (this.U > 0) {
            eO();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            final long j = jElapsedRealtime - this.T;
            final nls nlsVar = this.A;
            final int i = this.U;
            Handler handler = nlsVar.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: nlk
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        String str = mgb.a;
                        mwk mwkVar = (mwk) nlsVar.b.a.j;
                        mwkVar.J(mwkVar.H(), 1018, new mez() { // from class: muw
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.mez
                            public final void a(Object obj) {
                            }
                        });
                    }
                });
            }
            this.U = 0;
            this.T = jElapsedRealtime;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void aR() {
        mde mdeVar = this.aa;
        if (mdeVar != null) {
            this.A.c(mdeVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void aS(long j, long j2, mau mauVar) {
        nkz nkzVar = this.ad;
        if (nkzVar != null) {
            nkzVar.c(j, j2, mauVar, ((ncn) this).o);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void aT() {
        nke nkeVar = this.O;
        if (nkeVar != null) {
            nkeVar.release();
            this.O = null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void aU(Object obj) throws Throwable {
        Surface surface = obj instanceof Surface ? (Surface) obj : null;
        if (this.j == surface) {
            if (surface != null) {
                aR();
                Surface surface2 = this.j;
                if (surface2 == null || !this.Q) {
                    return;
                }
                this.A.b(surface2);
                return;
            }
            return;
        }
        this.j = surface;
        if (this.K == null) {
            this.D.j(surface);
        }
        this.Q = false;
        int i = this.c;
        ncf ncfVar = ((ncn) this).n;
        if (ncfVar != null && this.K == null) {
            nci nciVar = ((ncn) this).p;
            mee.f(nciVar);
            if (!aV(nciVar) || this.I) {
                aq();
                ao();
            } else {
                Surface surfaceAO = aO(nciVar);
                if (surfaceAO != null) {
                    ncfVar.k(surfaceAO);
                } else {
                    if (Build.VERSION.SDK_INT < 35) {
                        throw new IllegalStateException();
                    }
                    ncfVar.g();
                }
            }
        }
        if (surface != null) {
            aR();
        } else {
            this.aa = null;
            nlx nlxVar = this.K;
            if (nlxVar != null) {
                nlxVar.c();
            }
        }
        if (i == 2) {
            nlx nlxVar2 = this.K;
            if (nlxVar2 != null) {
                nlxVar2.e(true);
            } else {
                this.D.c(true);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean aV(nci nciVar) {
        if (this.K != null) {
            return true;
        }
        Surface surface = this.j;
        return (surface != null && surface.isValid()) || aK(nciVar) || aM(nciVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mpc
    protected final void A() {
        aQ();
        final int i = this.Y;
        if (i != 0) {
            final nls nlsVar = this.A;
            final long j = this.X;
            Handler handler = nlsVar.a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: nlm
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        String str = mgb.a;
                        mwk mwkVar = (mwk) nlsVar.b.a.j;
                        mwkVar.J(mwkVar.H(), 1021, new mez() { // from class: mvd
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.mez
                            public final void a(Object obj) {
                            }
                        });
                    }
                });
            }
            this.X = 0L;
            this.Y = 0;
        }
        nlx nlxVar = this.K;
        if (nlxVar != null) {
            nlxVar.r();
        } else {
            this.D.e();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ncn, defpackage.mpc
    protected final void B(mau[] mauVarArr, long j, long j2, nen nenVar) {
        super.B(mauVarArr, j, j2, nenVar);
        mcl mclVar = this.h;
        if (mclVar.q()) {
            this.af = -9223372036854775807L;
        } else {
            this.af = mclVar.o(nenVar.a, new mcj()).d;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ncn, defpackage.mpc, defpackage.mth
    public final void I(float f, float f2) throws Throwable {
        super.I(f, f2);
        nlx nlxVar = this.K;
        if (nlxVar != null) {
            nlxVar.m(f);
        } else {
            this.D.k(f);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mth, defpackage.mtk
    public final String R() {
        return "MediaCodecVideoRenderer";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ncn, defpackage.mth
    public final void S(long j, long j2) throws Throwable {
        nlx nlxVar = this.K;
        if (nlxVar != null) {
            try {
                nlxVar.h(j, j2);
            } catch (nlw e) {
                throw h(e, e.a, 7001);
            }
        }
        super.S(j, j2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ncn, defpackage.mth
    public final boolean T() {
        if (!((ncn) this).r) {
            return false;
        }
        nlx nlxVar = this.K;
        return nlxVar == null || nlxVar.t();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ncn, defpackage.mth
    public final boolean U() {
        boolean zU = super.U();
        nlx nlxVar = this.K;
        if (nlxVar != null) {
            return nlxVar.v(zU);
        }
        if (zU && ((ncn) this).n == null) {
            return true;
        }
        return this.D.l(zU);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ncn
    protected final int W(ncp ncpVar, mau mauVar) {
        boolean z;
        String str = mauVar.o;
        int i = 0;
        if (!mbw.l(str)) {
            return mti.a(0);
        }
        Context context = this.y;
        boolean z2 = mauVar.s != null;
        List listAP = aP(context, ncpVar, mauVar, z2, false);
        if (z2 && listAP.isEmpty()) {
            listAP = aP(context, ncpVar, mauVar, false, false);
        }
        if (listAP.isEmpty()) {
            return mti.a(1);
        }
        if (!ax(mauVar)) {
            return mti.a(2);
        }
        nci nciVar = (nci) listAP.get(0);
        boolean zE = nciVar.e(mauVar);
        if (zE) {
            z = true;
        } else {
            for (int i2 = 1; i2 < listAP.size(); i2++) {
                nci nciVar2 = (nci) listAP.get(i2);
                if (nciVar2.e(mauVar)) {
                    z = false;
                    zE = true;
                    nciVar = nciVar2;
                    break;
                }
            }
            z = true;
        }
        int i3 = true != zE ? 3 : 4;
        int i4 = true != nciVar.g(mauVar) ? 8 : 16;
        int i5 = true != nciVar.g ? 0 : 64;
        int i6 = true != z ? 0 : 128;
        if ("video/dolby-vision".equals(str) && !njz.a(context)) {
            i6 = 256;
        }
        int i7 = i6;
        if (zE) {
            List listAP2 = aP(context, ncpVar, mauVar, z2, true);
            if (!listAP2.isEmpty()) {
                nci nciVar3 = (nci) ncy.d(listAP2, mauVar).get(0);
                if (nciVar3.e(mauVar) && nciVar3.g(mauVar)) {
                    i = 32;
                }
            }
        }
        return mti.c(i3, i4, i, i5, i7, 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ncn
    protected final mpe X(nci nciVar, mau mauVar, mau mauVar2) throws NumberFormatException {
        int i;
        int i2;
        mpe mpeVarB = nciVar.b(mauVar, mauVar2);
        int i3 = mpeVarB.e;
        nkb nkbVar = this.H;
        mee.f(nkbVar);
        if (mauVar2.v > nkbVar.a || mauVar2.w > nkbVar.b) {
            i3 |= 256;
        }
        if (aC(nciVar, mauVar2) > nkbVar.c) {
            i3 |= 64;
        }
        String str = nciVar.a;
        if (i3 != 0) {
            i2 = 0;
            i = i3;
        } else {
            i = 0;
            i2 = mpeVarB.d;
        }
        return new mpe(str, mauVar, mauVar2, i2, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ncn
    protected final mpe Y(msa msaVar) {
        final mpe mpeVarY = super.Y(msaVar);
        final mau mauVar = msaVar.b;
        mee.f(mauVar);
        final nls nlsVar = this.A;
        Handler handler = nlsVar.a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: nlp
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    String str = mgb.a;
                    mwk mwkVar = (mwk) nlsVar.b.a.j;
                    mwkVar.J(mwkVar.I(), 1017, new mez() { // from class: mvm
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.mez
                        public final void a(Object obj) {
                        }
                    });
                }
            });
        }
        return mpeVarY;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ncn
    protected final ncd Z(nci nciVar, mau mauVar, MediaCrypto mediaCrypto, float f) throws NumberFormatException {
        nkb nkbVar;
        Point pointA;
        int i;
        int i2;
        int i3;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        boolean z;
        mau[] mauVarArr;
        char c;
        boolean z2;
        int i4;
        int iAB;
        mau[] mauVarArrO = O();
        int length = mauVarArrO.length;
        int iAC = aC(nciVar, mauVar);
        int i5 = mauVar.w;
        int i6 = mauVar.v;
        if (length == 1) {
            if (iAC != -1 && (iAB = aB(nciVar, mauVar)) != -1) {
                iAC = Math.min((int) (iAC * 1.5f), iAB);
            }
            nkbVar = new nkb(i6, i5, iAC);
        } else {
            int iMax = i5;
            int iMax2 = i6;
            int i7 = 0;
            boolean z3 = false;
            while (i7 < length) {
                mau mauVar2 = mauVarArrO[i7];
                mag magVar = mauVar.E;
                if (magVar != null && mauVar2.E == null) {
                    mat matVar = new mat(mauVar2);
                    matVar.C = magVar;
                    mauVar2 = new mau(matVar);
                }
                if (nciVar.b(mauVar, mauVar2).d != 0) {
                    int i8 = mauVar2.v;
                    c = 65535;
                    if (i8 != -1) {
                        mauVarArr = mauVarArrO;
                        if (mauVar2.w != -1) {
                            z2 = false;
                        }
                        z3 |= z2;
                        iMax2 = Math.max(iMax2, i8);
                        iMax = Math.max(iMax, mauVar2.w);
                        iAC = Math.max(iAC, aC(nciVar, mauVar2));
                    } else {
                        mauVarArr = mauVarArrO;
                    }
                    z2 = true;
                    z3 |= z2;
                    iMax2 = Math.max(iMax2, i8);
                    iMax = Math.max(iMax, mauVar2.w);
                    iAC = Math.max(iAC, aC(nciVar, mauVar2));
                } else {
                    mauVarArr = mauVarArrO;
                    c = 65535;
                }
                i7++;
                mauVarArrO = mauVarArr;
            }
            if (z3) {
                mff.f("MediaCodecVideoRenderer", a.s(iMax, iMax2, "Resolutions unknown. Codec max resolution: ", "x"));
                boolean z4 = i5 > i6;
                int i9 = z4 ? i5 : i6;
                int i10 = true != z4 ? i5 : i6;
                int[] iArr = l;
                int i11 = 0;
                while (i11 < 9) {
                    float f2 = i9;
                    float f3 = i10;
                    int i12 = iArr[i11];
                    int i13 = i11;
                    float f4 = i12;
                    if (i12 <= i9 || (i = (int) (f4 * (f3 / f2))) <= i10) {
                        break;
                    }
                    int i14 = i9;
                    if (true != z4) {
                        i2 = i10;
                        i3 = i12;
                    } else {
                        i2 = i10;
                        i3 = i;
                    }
                    if (true != z4) {
                        i12 = i;
                    }
                    MediaCodecInfo.CodecCapabilities codecCapabilities = nciVar.d;
                    pointA = (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) ? null : nci.a(videoCapabilities, i3, i12);
                    float f5 = mauVar.z;
                    if (pointA != null) {
                        z = z4;
                        if (nciVar.h(pointA.x, pointA.y, f5)) {
                            break;
                        }
                    } else {
                        z = z4;
                    }
                    i11 = i13 + 1;
                    i9 = i14;
                    i10 = i2;
                    z4 = z;
                }
                pointA = null;
                if (pointA != null) {
                    iMax2 = Math.max(iMax2, pointA.x);
                    iMax = Math.max(iMax, pointA.y);
                    mat matVar2 = new mat(mauVar);
                    matVar2.t = iMax2;
                    matVar2.u = iMax;
                    iAC = Math.max(iAC, aB(nciVar, new mau(matVar2)));
                    mff.f("MediaCodecVideoRenderer", a.s(iMax, iMax2, "Codec max resolution adjusted to: ", "x"));
                }
            }
            nkbVar = new nkb(iMax2, iMax, iAC);
        }
        String str = nciVar.c;
        this.H = nkbVar;
        boolean z5 = this.C;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("width", i6);
        mediaFormat.setInteger("height", i5);
        mfi.f(mediaFormat, mauVar.r);
        mfi.g(mediaFormat, mauVar.z);
        mfi.d(mediaFormat, "rotation-degrees", mauVar.A);
        mfi.c(mediaFormat, mauVar.E);
        if ("video/dolby-vision".equals(mauVar.o)) {
            int i15 = ncy.a;
            Pair pairA = mek.a(mauVar);
            if (pairA != null) {
                mfi.d(mediaFormat, "profile", ((Integer) pairA.first).intValue());
            }
        }
        mediaFormat.setInteger("max-width", nkbVar.a);
        mediaFormat.setInteger("max-height", nkbVar.b);
        mfi.d(mediaFormat, "max-input-size", nkbVar.c);
        mediaFormat.setInteger("priority", 0);
        if (f != -1.0f) {
            mediaFormat.setFloat("operating-rate", f);
        }
        if (z5) {
            mediaFormat.setInteger("no-post-process", 1);
            i4 = 0;
            mediaFormat.setInteger("auto-frc", 0);
        } else {
            i4 = 0;
        }
        if (Build.VERSION.SDK_INT >= 35) {
            mediaFormat.setInteger(BusinessInfoDatabaseConstants.BusinessInfoPropertiesTableConstants.Columns.IMPORTANCE, Math.max(i4, -this.ab));
        }
        Surface surfaceAO = aO(nciVar);
        if (this.K != null && !mgb.Z(this.y)) {
            mediaFormat.setInteger("allow-frame-drop", 0);
        }
        return new ncd(nciVar, mediaFormat, mauVar, surfaceAO, mediaCrypto, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ncn
    protected final void aA() {
        this.ai = 0;
        this.W++;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Possible override for method ncn.aD()V */
    protected final long aD() {
        return -this.ae;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void aE() {
        this.A.b(this.j);
        this.Q = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected final void aF(int i, int i2) {
        mpd mpdVar = this.t;
        mpdVar.h += i;
        int i3 = i + i2;
        mpdVar.g += i3;
        this.U += i3;
        int i4 = this.V + i3;
        this.V = i4;
        mpdVar.i = Math.max(i4, mpdVar.i);
        int i5 = this.B;
        if (i5 <= 0 || this.U < i5) {
            return;
        }
        aQ();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected final void aG(long j) {
        mpd mpdVar = this.t;
        mpdVar.k += j;
        mpdVar.l++;
        this.X += j;
        this.Y++;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected final void aI(ncf ncfVar, int i, long j) {
        Trace.beginSection("releaseOutputBuffer");
        ncfVar.j(i, j);
        Trace.endSection();
        this.t.e++;
        this.V = 0;
        if (this.K == null) {
            mde mdeVar = this.k;
            if (!mdeVar.equals(mde.a) && !mdeVar.equals(this.aa)) {
                this.aa = mdeVar;
                this.A.c(mdeVar);
            }
            if (!this.D.m() || this.j == null) {
                return;
            }
            aE();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nlb
    public final boolean aJ(long j, long j2, boolean z, boolean z2) throws Throwable {
        int iEN;
        if (this.K != null && this.z) {
            j2 -= aD();
        }
        long j3 = this.F;
        if (j3 != -9223372036854775807L) {
            this.ah = j2 > this.f + 200000 && j < j3;
        }
        if (j >= -500000 || z || (iEN = eN(j2)) == 0) {
            return false;
        }
        if (z2) {
            mpd mpdVar = this.t;
            int i = mpdVar.d + iEN;
            mpdVar.d = i;
            mpdVar.f += this.W;
            mpdVar.d = i + this.G.size();
        } else {
            this.t.j++;
            aF(iEN + this.G.size(), this.W);
        }
        ay();
        nlx nlxVar = this.K;
        if (nlxVar != null) {
            nlxVar.d(false);
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected final void aL(ncf ncfVar, int i) {
        Trace.beginSection("skipVideoBuffer");
        ncfVar.o(i);
        Trace.endSection();
        this.t.f++;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ncn
    protected final List aa(ncp ncpVar, mau mauVar, boolean z) {
        return ncy.d(aP(this.y, ncpVar, mauVar, z, false), mauVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ncn
    protected final void ab(mix mixVar) {
        if (this.J) {
            ByteBuffer byteBuffer = mixVar.g;
            mee.f(byteBuffer);
            if (byteBuffer.remaining() >= 7) {
                byte b = byteBuffer.get();
                short s = byteBuffer.getShort();
                short s2 = byteBuffer.getShort();
                byte b2 = byteBuffer.get();
                byte b3 = byteBuffer.get();
                byteBuffer.position(0);
                if (b == -75 && s == 60 && s2 == 1 && b2 == 4) {
                    if (b3 == 0 || b3 == 1) {
                        byte[] bArr = new byte[byteBuffer.remaining()];
                        byteBuffer.get(bArr);
                        byteBuffer.position(0);
                        ncf ncfVar = ((ncn) this).n;
                        mee.f(ncfVar);
                        Bundle bundle = new Bundle();
                        bundle.putByteArray("hdr10-plus-info", bArr);
                        ncfVar.l(bundle);
                    }
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ncn
    protected final void ac(final Exception exc) {
        mff.d("MediaCodecVideoRenderer", "Video codec error", exc);
        final nls nlsVar = this.A;
        Handler handler = nlsVar.a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: nln
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    String str = mgb.a;
                    mwk mwkVar = (mwk) nlsVar.b.a.j;
                    mwkVar.J(mwkVar.I(), 1030, new mez() { // from class: muj
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.mez
                        public final void a(Object obj) {
                        }
                    });
                }
            });
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ncn
    protected final void ad(final String str) {
        final nls nlsVar = this.A;
        Handler handler = nlsVar.a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: nlr
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    String str2 = mgb.a;
                    mwk mwkVar = (mwk) nlsVar.b.a.j;
                    mwkVar.J(mwkVar.I(), 1019, new mez() { // from class: muv
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.mez
                        public final void a(Object obj) {
                        }
                    });
                }
            });
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ncn
    protected final void ae(mau mauVar, MediaFormat mediaFormat) {
        ncf ncfVar = ((ncn) this).n;
        if (ncfVar != null) {
            ncfVar.m(this.R);
        }
        mee.f(mediaFormat);
        boolean z = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
        int integer = z ? (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1 : mediaFormat.getInteger("width");
        int integer2 = z ? (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1 : mediaFormat.getInteger("height");
        float f = mauVar.B;
        int i = mauVar.A;
        if (i == 90 || i == 270) {
            f = 1.0f / f;
            int i2 = integer2;
            integer2 = integer;
            integer = i2;
        }
        this.k = new mde(integer, integer2, f);
        nlx nlxVar = this.K;
        if (nlxVar == null || !this.ag) {
            this.D.i(mauVar.z);
        } else {
            mat matVar = new mat(mauVar);
            matVar.t = integer;
            matVar.u = integer2;
            matVar.z = f;
            mau mauVar2 = new mau(matVar);
            int i3 = this.M;
            List list = this.N;
            if (list == null) {
                int i4 = ekgb.d;
                list = ekoe.a;
            }
            nlxVar.w(mauVar2, am(), i3, list);
            this.M = 2;
        }
        this.ag = false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ncn
    protected final void af() {
        nlx nlxVar = this.K;
        if (nlxVar != null) {
            nlxVar.p();
            if (this.ae == -9223372036854775807L) {
                this.ae = am();
            }
            this.K.i(aD());
        } else {
            this.D.f(2);
        }
        this.ag = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ncn
    protected final void ag() {
        nlx nlxVar = this.K;
        if (nlxVar != null) {
            nlxVar.p();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ncn
    protected final boolean ah(long j, long j2, ncf ncfVar, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, mau mauVar) {
        mee.f(ncfVar);
        long jAl = j3 - al();
        int i4 = 0;
        while (true) {
            PriorityQueue priorityQueue = this.G;
            Long l2 = (Long) priorityQueue.peek();
            if (l2 == null || l2.longValue() >= j3) {
                break;
            }
            priorityQueue.poll();
            i4++;
        }
        aF(i4, 0);
        nlx nlxVar = this.K;
        if (nlxVar != null) {
            if (!z || z2) {
                return nlxVar.s(j3, new njy(this, ncfVar, i));
            }
            aL(ncfVar, i);
            return true;
        }
        nlc nlcVar = this.D;
        long jAm = am();
        nla nlaVar = this.E;
        int iA = nlcVar.a(j3, j, j2, jAm, z, z2, nlaVar);
        if (iA == 0) {
            eO();
            long jNanoTime = System.nanoTime();
            aS(jAl, jNanoTime, mauVar);
            aI(ncfVar, i, jNanoTime);
            aG(nlaVar.a);
            return true;
        }
        if (iA == 1) {
            mee.g(ncfVar);
            long j4 = nlaVar.b;
            long j5 = nlaVar.a;
            if (j4 == this.Z) {
                aL(ncfVar, i);
            } else {
                aS(jAl, j4, mauVar);
                aI(ncfVar, i, j4);
            }
            aG(j5);
            this.Z = j4;
            return true;
        }
        if (iA != 2) {
            if (iA != 3) {
                return false;
            }
            aL(ncfVar, i);
            aG(nlaVar.a);
            return true;
        }
        Trace.beginSection("dropVideoBuffer");
        ncfVar.o(i);
        Trace.endSection();
        aF(0, 1);
        aG(nlaVar.a);
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ncn
    protected final float aj(float f, mau[] mauVarArr) {
        float fMax = -1.0f;
        for (mau mauVar : mauVarArr) {
            float f2 = mauVar.z;
            if (f2 != -1.0f) {
                fMax = Math.max(fMax, f2);
            }
        }
        if (fMax == -1.0f) {
            return -1.0f;
        }
        return fMax * f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ncn
    protected final void ak(String str, final long j, final long j2) {
        final String str2;
        final nls nlsVar = this.A;
        Handler handler = nlsVar.a;
        if (handler != null) {
            str2 = str;
            handler.post(new Runnable() { // from class: nli
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    String str3 = mgb.a;
                    mwk mwkVar = (mwk) nlsVar.b.a.j;
                    mwkVar.J(mwkVar.I(), 1016, new mez() { // from class: mwa
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.mez
                        public final void a(Object obj) {
                        }
                    });
                }
            });
        } else {
            str2 = str;
        }
        this.I = aH(str2);
        nci nciVar = ((ncn) this).p;
        mee.f(nciVar);
        boolean z = false;
        if (Build.VERSION.SDK_INT >= 29 && "video/x-vnd.on2.vp9".equals(nciVar.b)) {
            MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArrI = nciVar.i();
            int length = codecProfileLevelArrI.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (codecProfileLevelArrI[i].profile == 16384) {
                    z = true;
                    break;
                }
                i++;
            }
        }
        this.J = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ncn
    protected final nch an(Throwable th, nci nciVar) {
        return new njw(th, nciVar, this.j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ncn
    protected final void ap(long j) {
        super.ap(j);
        this.W--;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ncn
    protected final void ar() {
        super.ar();
        this.G.clear();
        this.ah = false;
        this.W = 0;
        this.ai = 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ncn
    protected final boolean at() {
        nci nciVar = ((ncn) this).p;
        if (this.K != null && nciVar != null) {
            String str = nciVar.a;
            if (str.equals("c2.mtk.avc.decoder") || str.equals("c2.mtk.hevc.decoder")) {
                aq();
                return true;
            }
        }
        return super.at();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ncn
    protected final boolean av(mix mixVar) {
        if (!M() && !mixVar.g() && this.af != -9223372036854775807L) {
            if (this.af - (mixVar.f - al()) > 100000) {
                boolean z = mixVar.f < this.f;
                if ((z || this.ah) && !mixVar.d() && mixVar.eR(VCardConfig.FLAG_APPEND_TYPE_PARAM)) {
                    mixVar.eP();
                    if (z) {
                        this.t.d++;
                    } else if (this.ah) {
                        this.G.add(Long.valueOf(mixVar.f));
                        this.ai++;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ncn
    protected final boolean aw(nci nciVar) {
        return aV(nciVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ncn
    protected final void az(mau mauVar) throws mpn {
        nlx nlxVar = this.K;
        if (nlxVar == null || nlxVar.u()) {
            return;
        }
        try {
            nlxVar.x(mauVar);
        } catch (nlw e) {
            throw h(e, mauVar, 7000);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mpc, defpackage.mth
    public final void q() {
        nlx nlxVar = this.K;
        if (nlxVar == null) {
            this.D.b();
            return;
        }
        int i = this.M;
        if (i == 0 || i == 1) {
            this.M = 0;
        } else {
            nlxVar.b();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ncn, defpackage.mpc, defpackage.mtd
    public final void r(int i, Object obj) throws Throwable {
        if (i == 1) {
            aU(obj);
            return;
        }
        if (i == 7) {
            mee.f(obj);
            nkz nkzVar = (nkz) obj;
            this.ad = nkzVar;
            nlx nlxVar = this.K;
            if (nlxVar != null) {
                nlxVar.o(nkzVar);
                return;
            }
            return;
        }
        if (i == 10) {
            mee.f(obj);
            int iIntValue = ((Integer) obj).intValue();
            if (this.ac != iIntValue) {
                this.ac = iIntValue;
                return;
            }
            return;
        }
        if (i == 4) {
            mee.f(obj);
            int iIntValue2 = ((Integer) obj).intValue();
            this.R = iIntValue2;
            ncf ncfVar = ((ncn) this).n;
            if (ncfVar != null) {
                ncfVar.m(iIntValue2);
                return;
            }
            return;
        }
        if (i == 5) {
            mee.f(obj);
            int iIntValue3 = ((Integer) obj).intValue();
            this.S = iIntValue3;
            nlx nlxVar2 = this.K;
            if (nlxVar2 != null) {
                nlxVar2.j(iIntValue3);
                return;
            } else {
                this.D.h(iIntValue3);
                return;
            }
        }
        if (i == 13) {
            mee.f(obj);
            List list = (List) obj;
            if (list.equals(mda.a)) {
                nlx nlxVar3 = this.K;
                if (nlxVar3 == null || !nlxVar3.u()) {
                    return;
                }
                nlxVar3.f();
                return;
            }
            this.N = list;
            nlx nlxVar4 = this.K;
            if (nlxVar4 != null) {
                nlxVar4.n(list);
                return;
            }
            return;
        }
        if (i == 14) {
            mee.f(obj);
            mft mftVar = (mft) obj;
            if (mftVar.c == 0 || mftVar.d == 0) {
                return;
            }
            this.P = mftVar;
            nlx nlxVar5 = this.K;
            if (nlxVar5 != null) {
                Surface surface = this.j;
                mee.g(surface);
                nlxVar5.l(surface, mftVar);
                return;
            }
            return;
        }
        switch (i) {
            case 16:
                mee.f(obj);
                this.ab = ((Integer) obj).intValue();
                ncf ncfVar2 = ((ncn) this).n;
                if (ncfVar2 != null && Build.VERSION.SDK_INT >= 35) {
                    Bundle bundle = new Bundle();
                    bundle.putInt(BusinessInfoDatabaseConstants.BusinessInfoPropertiesTableConstants.Columns.IMPORTANCE, Math.max(0, -this.ab));
                    ncfVar2.l(bundle);
                    break;
                }
                break;
            case 17:
                Surface surface2 = this.j;
                aU(null);
                mee.f(obj);
                ((nkc) obj).r(1, surface2);
                break;
            case 18:
                break;
            default:
                super.r(i, obj);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ncn, defpackage.mpc
    protected final void u() {
        this.aa = null;
        this.af = -9223372036854775807L;
        this.Q = false;
        try {
            super.u();
        } finally {
            nls nlsVar = this.A;
            nlsVar.a(this.t);
            nlsVar.c(mde.a);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ncn, defpackage.mpc
    protected final void v(boolean z, boolean z2) {
        nlx nlxVar;
        super.v(z, z2);
        Q();
        mee.c(true);
        final nls nlsVar = this.A;
        final mpd mpdVar = this.t;
        Handler handler = nlsVar.a;
        if (handler != null) {
            handler.post(new Runnable() { // from class: nlo
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    String str = mgb.a;
                    mwk mwkVar = (mwk) nlsVar.b.a.j;
                    mwkVar.J(mwkVar.I(), 1015, new mez() { // from class: mvu
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.mez
                        public final void a(Object obj) {
                        }
                    });
                }
            });
        }
        if (!this.L) {
            if (this.N != null && this.K == null) {
                nkj nkjVar = new nkj(this.y, this.D);
                nkjVar.d = true;
                nkjVar.e = eO();
                mee.c(!nkjVar.f);
                if (nkjVar.c == null) {
                    nkjVar.c = new nku();
                }
                nkw nkwVar = new nkw(nkjVar);
                nkjVar.f = true;
                nkwVar.u = 1;
                SparseArray sparseArray = nkwVar.d;
                if (mgb.U(sparseArray, 0)) {
                    nlxVar = (nlx) sparseArray.get(0);
                } else {
                    nkq nkqVar = new nkq(nkwVar, nkwVar.b);
                    nkwVar.h.add(nkqVar);
                    sparseArray.put(0, nkqVar);
                    nlxVar = nkqVar;
                }
                this.K = nlxVar;
            }
            this.L = true;
        }
        int i = !z2 ? 1 : 0;
        nlx nlxVar2 = this.K;
        if (nlxVar2 == null) {
            nlc nlcVar = this.D;
            nlcVar.a = eO();
            nlcVar.f(i);
            return;
        }
        nlxVar2.k(new njx(this), eoqg.a);
        nkz nkzVar = this.ad;
        if (nkzVar != null) {
            this.K.o(nkzVar);
        }
        if (this.j != null && !this.P.equals(mft.a)) {
            this.K.l(this.j, this.P);
        }
        this.K.j(this.S);
        this.K.m(((ncn) this).m);
        List list = this.N;
        if (list != null) {
            this.K.n(list);
        }
        this.M = i;
        this.u = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ncn, defpackage.mpc
    protected final void w(long j, boolean z) {
        nlx nlxVar = this.K;
        if (nlxVar != null && !z) {
            nlxVar.d(true);
        }
        super.w(j, z);
        if (this.K == null) {
            this.D.g();
        }
        if (z) {
            nlx nlxVar2 = this.K;
            if (nlxVar2 != null) {
                nlxVar2.e(false);
            } else {
                this.D.c(false);
            }
        }
        this.V = 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mpc
    protected final void x() {
        nlx nlxVar = this.K;
        if (nlxVar == null || !this.z) {
            return;
        }
        nlxVar.g();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ncn, defpackage.mpc
    protected final void y() {
        try {
            super.y();
        } finally {
            this.L = false;
            this.ae = -9223372036854775807L;
            aT();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mpc
    protected final void z() {
        this.U = 0;
        eO();
        this.T = SystemClock.elapsedRealtime();
        this.X = 0L;
        this.Y = 0;
        nlx nlxVar = this.K;
        if (nlxVar != null) {
            nlxVar.q();
        } else {
            this.D.d();
        }
    }
}
