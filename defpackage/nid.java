package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.media.AudioFormat;
import android.media.Spatializer;
import android.media.Spatializer$OnSpatializerStateChangedListener;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import android.view.Display;
import android.view.WindowManager;
import android.view.accessibility.CaptioningManager;
import androidx.car.app.model.Alert;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.RandomAccess;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class nid extends nij implements mtj {
    public static final eknw a = eknw.d(new Comparator() { // from class: nhe
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            Integer num = (Integer) obj;
            Integer num2 = (Integer) obj2;
            eknw eknwVar = nid.a;
            if (num.intValue() == -1) {
                return num2.intValue() == -1 ? 0 : -1;
            }
            if (num2.intValue() == -1) {
                return 1;
            }
            return num.intValue() - num2.intValue();
        }
    });
    public final Object b;
    public final Context c;
    public nhs d;
    public nhw e;
    public mac f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public nid(Context context) {
        nhs nhsVar = nhs.F;
        this.b = new Object();
        this.c = context != null ? context.getApplicationContext() : null;
        if (nhsVar instanceof nhs) {
            this.d = nhsVar;
        } else {
            nhr nhrVar = new nhr(nhsVar);
            nhrVar.f(nhsVar);
            this.d = new nhs(nhrVar);
        }
        this.f = mac.a;
        if (this.d.Q && context == null) {
            mff.f("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected static int a(mau mauVar, String str, boolean z) {
        if (!TextUtils.isEmpty(str) && str.equals(mauVar.d)) {
            return 4;
        }
        String strF = f(str);
        String strF2 = f(mauVar.d);
        if (strF2 == null || strF == null) {
            return (z && strF2 == null) ? 1 : 0;
        }
        if (strF2.startsWith(strF) || strF.startsWith(strF2)) {
            return 3;
        }
        return mgb.ai(strF2, "-")[0].equals(mgb.ai(strF, "-")[0]) ? 2 : 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int b(int i, int i2) {
        return (i == 0 || i != i2) ? Integer.bitCount(i & i2) : Alert.DURATION_SHOW_INDEFINITELY;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected static String f(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "und")) {
            return null;
        }
        return str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void p(ngo ngoVar, mcq mcqVar, Map map) {
        mcn mcnVar;
        for (int i = 0; i < ngoVar.b; i++) {
            mcn mcnVar2 = (mcn) mcqVar.D.get(ngoVar.b(i));
            if (mcnVar2 != null && ((mcnVar = (mcn) map.get(Integer.valueOf(mcnVar2.a()))) == null || (mcnVar.b.isEmpty() && !mcnVar2.b.isEmpty()))) {
                map.put(Integer.valueOf(mcnVar2.a()), mcnVar2);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void q(nhs nhsVar) {
        boolean zEquals;
        synchronized (this.b) {
            zEquals = this.d.equals(nhsVar);
            this.d = nhsVar;
        }
        if (zEquals) {
            return;
        }
        if (nhsVar.Q && this.c == null) {
            mff.f("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
        o();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final Pair r(int i, nii niiVar, int[][][] iArr, nhy nhyVar, Comparator comparator) {
        RandomAccess randomAccessR;
        nii niiVar2 = niiVar;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (i2 < niiVar2.a) {
            if (i == niiVar2.a(i2)) {
                ngo ngoVarC = niiVar2.c(i2);
                for (int i3 = 0; i3 < ngoVarC.b; i3++) {
                    mcm mcmVarB = ngoVarC.b(i3);
                    List listA = nhyVar.a(i2, mcmVarB, iArr[i2][i3]);
                    int i4 = mcmVarB.a;
                    boolean[] zArr = new boolean[i4];
                    int i5 = 0;
                    while (i5 < i4) {
                        int i6 = i5 + 1;
                        nhz nhzVar = (nhz) listA.get(i5);
                        int iB = nhzVar.b();
                        if (!zArr[i5] && iB != 0) {
                            boolean z = true;
                            if (iB == 1) {
                                randomAccessR = ekgb.r(nhzVar);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(nhzVar);
                                int i7 = i6;
                                while (i7 < i4) {
                                    boolean z2 = z;
                                    nhz nhzVar2 = (nhz) listA.get(i7);
                                    if (nhzVar2.b() == 2 && nhzVar.c(nhzVar2)) {
                                        arrayList2.add(nhzVar2);
                                        zArr[i7] = z2;
                                    }
                                    i7++;
                                    z = z2;
                                }
                                randomAccessR = arrayList2;
                            }
                            arrayList.add(randomAccessR);
                        }
                        i5 = i6;
                    }
                }
            }
            i2++;
            niiVar2 = niiVar;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i8 = 0; i8 < list.size(); i8++) {
            iArr2[i8] = ((nhz) list.get(i8)).c;
        }
        nhz nhzVar3 = (nhz) list.get(0);
        return Pair.create(new nie(nhzVar3.b, iArr2), Integer.valueOf(nhzVar3.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: c()Lmcq; */
    @Override // defpackage.nim
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public final nhs c() {
        nhs nhsVar;
        synchronized (this.b) {
            nhsVar = this.d;
        }
        return nhsVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g() {
        boolean z;
        nhw nhwVar;
        synchronized (this.b) {
            z = false;
            if (this.d.Q && Build.VERSION.SDK_INT >= 32 && (nhwVar = this.e) != null && nhwVar.b) {
                z = true;
            }
        }
        if (z) {
            o();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nim
    public final void h() {
        nhw nhwVar;
        Spatializer spatializer;
        Spatializer$OnSpatializerStateChangedListener spatializer$OnSpatializerStateChangedListener;
        Handler handler;
        if (Build.VERSION.SDK_INT >= 32 && (nhwVar = this.e) != null && (spatializer = nhwVar.a) != null && (spatializer$OnSpatializerStateChangedListener = nhwVar.d) != null && (handler = nhwVar.c) != null) {
            spatializer.removeOnSpatializerStateChangedListener(spatializer$OnSpatializerStateChangedListener);
            handler.removeCallbacksAndMessages(null);
        }
        this.g = null;
        this.h = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nim
    public final void i(mac macVar) {
        if (this.f.equals(macVar)) {
            return;
        }
        this.f = macVar;
        g();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nim
    public final void j(mcq mcqVar) {
        if (mcqVar instanceof nhs) {
            q((nhs) mcqVar);
        }
        nhr nhrVar = new nhr(c());
        nhrVar.f(mcqVar);
        q(new nhs(nhrVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:271:0x00fa */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:290:0x0242 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:306:0x034e */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:319:0x042c */
    /* JADX DEBUG: Type inference failed for r6v10. Raw type applied. Possible types: E */
    /* JADX DEBUG: Type inference failed for r7v17. Raw type applied. Possible types: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00f4 A[PHI: r16
      0x00f4: PHI (r16v14 int) = (r16v13 int), (r16v16 int), (r16v16 int), (r16v16 int), (r16v16 int) binds: [B:60:0x00f7, B:272:0x00f4, B:52:0x00da, B:54:0x00e8, B:55:0x00ea] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r10v24, types: [nhq] */
    /* JADX WARN: Type inference failed for: r13v5, types: [nie] */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r17v12 */
    /* JADX WARN: Type inference failed for: r17v14 */
    /* JADX WARN: Type inference failed for: r17v15 */
    /* JADX WARN: Type inference failed for: r6v0, types: [nie[]] */
    /* JADX WARN: Type inference failed for: r9v11, types: [nie] */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v26, types: [nhq] */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v29 */
    /* JADX WARN: Type inference failed for: r9v30 */
    @Override // defpackage.nij
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final Pair k(nii niiVar, int[][][] iArr, final int[] iArr2) throws NumberFormatException {
        final nhs nhsVar;
        int i;
        int i2;
        final boolean z;
        int i3;
        ?? r17;
        final Point point;
        Pair pairR;
        final String languageTag;
        long j;
        int[] iArr3;
        int length;
        long j2;
        nie[] nieVarArr;
        int[] iArr4;
        Object obj;
        int i4;
        int i5;
        Context context;
        CaptioningManager captioningManager;
        Locale locale;
        Context context2;
        boolean z2;
        boolean z3;
        String[] strArrAh;
        boolean z4;
        int[][][] iArr5 = iArr;
        synchronized (this.b) {
            nhsVar = this.d;
        }
        if (nhsVar.Q && Build.VERSION.SDK_INT >= 32 && this.e == null) {
            this.e = new nhw(this.c, this);
        }
        int i6 = niiVar.a;
        ?? r6 = new nie[i6];
        int i7 = 0;
        while (true) {
            i = 2;
            i2 = 1;
            if (i7 >= i6) {
                z = false;
                break;
            }
            if (niiVar.a(i7) == 2 && niiVar.c(i7).b > 0) {
                z = true;
                break;
            }
            i7++;
        }
        Pair pairR2 = r(1, niiVar, iArr5, new nhy() { // from class: nhj
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.nhy
            public final List a(int i8, mcm mcmVar, int[] iArr6) {
                final nid nidVar = this.a;
                final nhs nhsVar2 = nhsVar;
                ejwm ejwmVar = new ejwm() { // from class: nhl
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
                    @Override // defpackage.ejwm
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final boolean a(Object obj2) throws IllegalArgumentException {
                        int i9;
                        nhw nhwVar;
                        char c;
                        nhw nhwVar2;
                        mau mauVar = (mau) obj2;
                        if (nhsVar2.Q && (i9 = mauVar.G) != -1 && i9 > 2) {
                            nid nidVar2 = nidVar;
                            String str = mauVar.o;
                            if (str != null) {
                                switch (str.hashCode()) {
                                    case -2123537834:
                                        if (!str.equals("audio/eac3-joc")) {
                                            c = 65535;
                                            break;
                                        } else {
                                            c = 2;
                                            break;
                                        }
                                    case 187078296:
                                        if (str.equals("audio/ac3")) {
                                            c = 0;
                                            break;
                                        }
                                        break;
                                    case 187078297:
                                        if (str.equals("audio/ac4")) {
                                            c = 3;
                                            break;
                                        }
                                        break;
                                    case 1504578661:
                                        if (str.equals("audio/eac3")) {
                                            c = 1;
                                            break;
                                        }
                                        break;
                                }
                                if ((c == 0 || c == 1 || c == 2 || c == 3) && (Build.VERSION.SDK_INT < 32 || (nhwVar2 = nidVar2.e) == null || !nhwVar2.b)) {
                                    return true;
                                }
                            }
                            if (Build.VERSION.SDK_INT >= 32 && (nhwVar = nidVar2.e) != null && nhwVar.b) {
                                Spatializer spatializer = nhwVar.a;
                                mee.f(spatializer);
                                if (spatializer.isAvailable()) {
                                    Spatializer spatializer2 = nidVar2.e.a;
                                    mee.f(spatializer2);
                                    if (spatializer2.isEnabled()) {
                                        nhw nhwVar3 = nidVar2.e;
                                        mac macVar = nidVar2.f;
                                        if (Objects.equals(str, "audio/eac3-joc")) {
                                            if (i9 == 16) {
                                                i9 = 12;
                                            }
                                        } else if (!Objects.equals(str, "audio/iamf") && Objects.equals(str, "audio/ac4") && (i9 == 18 || i9 == 21)) {
                                            i9 = 24;
                                        }
                                        int iH = mgb.h(i9);
                                        if (iH != 0) {
                                            AudioFormat.Builder channelMask = new AudioFormat.Builder().setEncoding(2).setChannelMask(iH);
                                            int i10 = mauVar.H;
                                            if (i10 != -1) {
                                                channelMask.setSampleRate(i10);
                                            }
                                            Spatializer spatializer3 = nhwVar3.a;
                                            mee.f(spatializer3);
                                            if (spatializer3.canBeSpatialized(macVar.a().a, channelMask.build())) {
                                                return true;
                                            }
                                        }
                                    }
                                }
                            }
                            return false;
                        }
                        return true;
                    }
                };
                int i9 = iArr2[i8];
                int i10 = ekgb.d;
                ekfw ekfwVar = new ekfw();
                for (int i11 = 0; i11 < mcmVar.a; i11++) {
                    ekfwVar.h(new nho(i8, mcmVar, i11, nhsVar2, iArr6[i11], z, ejwmVar));
                }
                return ekfwVar.g();
            }
        }, new Comparator() { // from class: nhk
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.Comparator
            public final int compare(Object obj2, Object obj3) {
                return ((nho) Collections.max((List) obj2)).a((nho) Collections.max((List) obj3));
            }
        });
        if (pairR2 != null) {
            r6[((Integer) pairR2.second).intValue()] = (nie) pairR2.first;
        }
        final String str = pairR2 == null ? null : ((nie) pairR2.first).a.a(((nie) pairR2.first).b[0]).d;
        int i8 = nhsVar.u.b;
        if (!nhsVar.k || (context2 = this.c) == null) {
            i3 = 0;
            r17 = 0;
            point = null;
        } else {
            String str2 = mgb.a;
            DisplayManager displayManager = (DisplayManager) context2.getSystemService("display");
            Display display = displayManager != null ? displayManager.getDisplay(0) : null;
            if (display == null) {
                WindowManager windowManager = (WindowManager) context2.getSystemService("window");
                mee.f(windowManager);
                display = windowManager.getDefaultDisplay();
            }
            if (display.getDisplayId() == 0 && mgb.ac(context2)) {
                String strM = Build.VERSION.SDK_INT < 28 ? mgb.M("sys.display-size") : mgb.M("vendor.display-size");
                if (TextUtils.isEmpty(strM)) {
                    i3 = 0;
                    z4 = false;
                } else {
                    try {
                        i3 = 0;
                        try {
                            strArrAh = mgb.ah(strM.trim(), "x");
                        } catch (NumberFormatException unused) {
                        }
                    } catch (NumberFormatException unused2) {
                        i3 = 0;
                    }
                    if (strArrAh.length == 2) {
                        int i9 = Integer.parseInt(strArrAh[0]);
                        int i10 = Integer.parseInt(strArrAh[1]);
                        if (i9 <= 0 || i10 <= 0) {
                            z3 = false;
                        } else {
                            z3 = false;
                            r17 = 0;
                            try {
                                point = new Point(i9, i10);
                            } catch (NumberFormatException unused3) {
                            }
                        }
                        mff.c("Util", "Invalid display size: ".concat(String.valueOf(strM)));
                        z4 = z3;
                    }
                }
                z2 = z4;
                if ("Sony".equals(Build.MANUFACTURER)) {
                    z2 = z4;
                    if (Build.MODEL.startsWith("BRAVIA")) {
                        z2 = z4;
                        if (context2.getPackageManager().hasSystemFeature("com.sony.dtv.hardware.panel.qfhd")) {
                            point = new Point(3840, 2160);
                            r17 = z4;
                        }
                    }
                }
            } else {
                i3 = 0;
                z2 = false;
            }
            point = new Point();
            Display.Mode mode = display.getMode();
            point.x = mode.getPhysicalWidth();
            point.y = mode.getPhysicalHeight();
            r17 = z2;
        }
        Pair pairR3 = r(2, niiVar, iArr5, new nhy() { // from class: nhh
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Removed duplicated region for block: B:29:0x004b  */
            /* JADX WARN: Removed duplicated region for block: B:32:0x0053  */
            /* JADX WARN: Removed duplicated region for block: B:33:0x005d  */
            @Override // defpackage.nhy
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final List a(int i11, mcm mcmVar, int[] iArr6) {
                int i12;
                int i13;
                int i14;
                int i15;
                Point point2;
                mcm mcmVar2 = mcmVar;
                eknw eknwVar = nid.a;
                int i16 = iArr2[i11];
                nhs nhsVar2 = nhsVar;
                Point point3 = point;
                int i17 = point3 != null ? point3.x : nhsVar2.i;
                int i18 = point3 != null ? point3.y : nhsVar2.j;
                boolean z5 = nhsVar2.l;
                if (i17 == Integer.MAX_VALUE || i18 == Integer.MAX_VALUE) {
                    i12 = Integer.MAX_VALUE;
                } else {
                    int i19 = Integer.MAX_VALUE;
                    for (int i20 = 0; i20 < mcmVar2.a; i20++) {
                        mau mauVarA = mcmVar2.a(i20);
                        int i21 = mauVarA.v;
                        if (i21 > 0 && (i13 = mauVarA.w) > 0) {
                            if (z5) {
                                if ((i21 > i13) != (i17 > i18)) {
                                    i15 = i18;
                                    i14 = i17;
                                }
                                int i22 = i21 * i14;
                                int i23 = i13 * i15;
                                if (i22 < i23) {
                                }
                                int i24 = i21 * i13;
                                if (i21 < ((int) (point2.x * 0.98f))) {
                                }
                            } else {
                                i14 = i18;
                                i15 = i17;
                                int i222 = i21 * i14;
                                int i232 = i13 * i15;
                                point2 = i222 < i232 ? new Point(i15, mgb.c(i232, i21)) : new Point(mgb.c(i222, i13), i14);
                                int i242 = i21 * i13;
                                if (i21 < ((int) (point2.x * 0.98f)) && i13 >= ((int) (point2.y * 0.98f)) && i242 < i19) {
                                    i19 = i242;
                                }
                            }
                        }
                    }
                    i12 = i19;
                }
                int i25 = ekgb.d;
                ekfw ekfwVar = new ekfw();
                int i26 = 0;
                while (i26 < mcmVar2.a) {
                    int iA = mcmVar2.a(i26).a();
                    ekfwVar.h(new nic(i11, mcmVar2, i26, nhsVar2, iArr6[i26], str, i12 == Integer.MAX_VALUE || (iA != -1 && iA <= i12)));
                    i26++;
                    mcmVar2 = mcmVar;
                }
                return ekfwVar.g();
            }
        }, new Comparator() { // from class: nhi
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.Comparator
            public final int compare(Object obj2, Object obj3) {
                List list = (List) obj2;
                List list2 = (List) obj3;
                return ekdr.b.d((nic) Collections.max(list, new Comparator() { // from class: nia
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.Comparator
                    public final int compare(Object obj4, Object obj5) {
                        nic nicVar = (nic) obj4;
                        nic nicVar2 = (nic) obj5;
                        ekdr ekdrVarE = ekdr.b.e(nicVar.h, nicVar2.h);
                        Integer numValueOf = Integer.valueOf(nicVar.m);
                        Integer numValueOf2 = Integer.valueOf(nicVar2.m);
                        ekop ekopVar = ekop.a;
                        ekdr ekdrVarD = ekdrVarE.d(numValueOf, numValueOf2, ekopVar).b(nicVar.n, nicVar2.n).b(nicVar.o, nicVar2.o).e(nicVar.p, nicVar2.p).b(nicVar.q, nicVar2.q).e(nicVar.i, nicVar2.i).e(nicVar.e, nicVar2.e).e(nicVar.g, nicVar2.g).d(Integer.valueOf(nicVar.l), Integer.valueOf(nicVar2.l), ekopVar);
                        boolean z5 = nicVar.r;
                        ekdr ekdrVarE2 = ekdrVarD.e(z5, nicVar2.r);
                        boolean z6 = nicVar.s;
                        ekdr ekdrVarE3 = ekdrVarE2.e(z6, nicVar2.s);
                        if (z5 && z6) {
                            ekdrVarE3 = ekdrVarE3.b(nicVar.t, nicVar2.t);
                        }
                        return ekdrVarE3.a();
                    }
                }), (nic) Collections.max(list2, new Comparator() { // from class: nia
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.Comparator
                    public final int compare(Object obj4, Object obj5) {
                        nic nicVar = (nic) obj4;
                        nic nicVar2 = (nic) obj5;
                        ekdr ekdrVarE = ekdr.b.e(nicVar.h, nicVar2.h);
                        Integer numValueOf = Integer.valueOf(nicVar.m);
                        Integer numValueOf2 = Integer.valueOf(nicVar2.m);
                        ekop ekopVar = ekop.a;
                        ekdr ekdrVarD = ekdrVarE.d(numValueOf, numValueOf2, ekopVar).b(nicVar.n, nicVar2.n).b(nicVar.o, nicVar2.o).e(nicVar.p, nicVar2.p).b(nicVar.q, nicVar2.q).e(nicVar.i, nicVar2.i).e(nicVar.e, nicVar2.e).e(nicVar.g, nicVar2.g).d(Integer.valueOf(nicVar.l), Integer.valueOf(nicVar2.l), ekopVar);
                        boolean z5 = nicVar.r;
                        ekdr ekdrVarE2 = ekdrVarD.e(z5, nicVar2.r);
                        boolean z6 = nicVar.s;
                        ekdr ekdrVarE3 = ekdrVarE2.e(z6, nicVar2.s);
                        if (z5 && z6) {
                            ekdrVarE3 = ekdrVarE3.b(nicVar.t, nicVar2.t);
                        }
                        return ekdrVarE3.a();
                    }
                }), new Comparator() { // from class: nia
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.Comparator
                    public final int compare(Object obj4, Object obj5) {
                        nic nicVar = (nic) obj4;
                        nic nicVar2 = (nic) obj5;
                        ekdr ekdrVarE = ekdr.b.e(nicVar.h, nicVar2.h);
                        Integer numValueOf = Integer.valueOf(nicVar.m);
                        Integer numValueOf2 = Integer.valueOf(nicVar2.m);
                        ekop ekopVar = ekop.a;
                        ekdr ekdrVarD = ekdrVarE.d(numValueOf, numValueOf2, ekopVar).b(nicVar.n, nicVar2.n).b(nicVar.o, nicVar2.o).e(nicVar.p, nicVar2.p).b(nicVar.q, nicVar2.q).e(nicVar.i, nicVar2.i).e(nicVar.e, nicVar2.e).e(nicVar.g, nicVar2.g).d(Integer.valueOf(nicVar.l), Integer.valueOf(nicVar2.l), ekopVar);
                        boolean z5 = nicVar.r;
                        ekdr ekdrVarE2 = ekdrVarD.e(z5, nicVar2.r);
                        boolean z6 = nicVar.s;
                        ekdr ekdrVarE3 = ekdrVarE2.e(z6, nicVar2.s);
                        if (z5 && z6) {
                            ekdrVarE3 = ekdrVarE3.b(nicVar.t, nicVar2.t);
                        }
                        return ekdrVarE3.a();
                    }
                }).b(list.size(), list2.size()).d((nic) Collections.max(list, new Comparator() { // from class: nib
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.Comparator
                    public final int compare(Object obj4, Object obj5) {
                        nic nicVar = (nic) obj4;
                        nic nicVar2 = (nic) obj5;
                        eknw eknwVarC = (nicVar.e && nicVar.h) ? nid.a : nid.a.c();
                        ekdr ekdrVar = ekdr.b;
                        boolean z5 = nicVar.f.B;
                        return ekdrVar.d(Integer.valueOf(nicVar.k), Integer.valueOf(nicVar2.k), eknwVarC).d(Integer.valueOf(nicVar.j), Integer.valueOf(nicVar2.j), eknwVarC).a();
                    }
                }), (nic) Collections.max(list2, new Comparator() { // from class: nib
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.Comparator
                    public final int compare(Object obj4, Object obj5) {
                        nic nicVar = (nic) obj4;
                        nic nicVar2 = (nic) obj5;
                        eknw eknwVarC = (nicVar.e && nicVar.h) ? nid.a : nid.a.c();
                        ekdr ekdrVar = ekdr.b;
                        boolean z5 = nicVar.f.B;
                        return ekdrVar.d(Integer.valueOf(nicVar.k), Integer.valueOf(nicVar2.k), eknwVarC).d(Integer.valueOf(nicVar.j), Integer.valueOf(nicVar2.j), eknwVarC).a();
                    }
                }), new Comparator() { // from class: nib
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.Comparator
                    public final int compare(Object obj4, Object obj5) {
                        nic nicVar = (nic) obj4;
                        nic nicVar2 = (nic) obj5;
                        eknw eknwVarC = (nicVar.e && nicVar.h) ? nid.a : nid.a.c();
                        ekdr ekdrVar = ekdr.b;
                        boolean z5 = nicVar.f.B;
                        return ekdrVar.d(Integer.valueOf(nicVar.k), Integer.valueOf(nicVar2.k), eknwVarC).d(Integer.valueOf(nicVar.j), Integer.valueOf(nicVar2.j), eknwVarC).a();
                    }
                }).a();
            }
        });
        boolean z5 = nhsVar.A;
        int i11 = 4;
        if (pairR3 == null) {
            int i12 = nhsVar.u.b;
            pairR = r(4, niiVar, iArr5, new nhy() { // from class: nhf
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.nhy
                public final List a(int i13, mcm mcmVar, int[] iArr6) {
                    eknw eknwVar = nid.a;
                    int i14 = ekgb.d;
                    ekfw ekfwVar = new ekfw();
                    for (int i15 = 0; i15 < mcmVar.a; i15++) {
                        ekfwVar.h(new nhp(i13, mcmVar, i15, nhsVar, iArr6[i15]));
                    }
                    return ekfwVar.g();
                }
            }, new Comparator() { // from class: nhg
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.Comparator
                public final int compare(Object obj2, Object obj3) {
                    return ((nhp) ((List) obj2).get(0)).compareTo((nhp) ((List) obj3).get(0));
                }
            });
        } else {
            pairR = r17;
        }
        if (pairR != null) {
            r6[((Integer) pairR.second).intValue()] = (nie) pairR.first;
        } else if (pairR3 != null) {
            r6[((Integer) pairR3.second).intValue()] = (nie) pairR3.first;
        }
        int i13 = nhsVar.u.b;
        if (!nhsVar.x || (context = this.c) == null || (captioningManager = (CaptioningManager) context.getSystemService("captioning")) == null || !captioningManager.isEnabled() || (locale = captioningManager.getLocale()) == null) {
            languageTag = r17;
        } else {
            String str3 = mgb.a;
            languageTag = locale.toLanguageTag();
        }
        int i14 = 3;
        Pair pairR4 = r(3, niiVar, iArr5, new nhy() { // from class: nhm
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.nhy
            public final List a(int i15, mcm mcmVar, int[] iArr6) {
                eknw eknwVar = nid.a;
                int i16 = ekgb.d;
                ekfw ekfwVar = new ekfw();
                for (int i17 = 0; i17 < mcmVar.a; i17++) {
                    ekfwVar.h(new nhx(i15, mcmVar, i17, nhsVar, iArr6[i17], str, languageTag));
                }
                return ekfwVar.g();
            }
        }, new Comparator() { // from class: nhn
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.Comparator
            public final int compare(Object obj2, Object obj3) {
                return ((nhx) ((List) obj2).get(0)).a((nhx) ((List) obj3).get(0));
            }
        });
        if (pairR4 != null) {
            r6[((Integer) pairR4.second).intValue()] = (nie) pairR4.first;
        }
        int i15 = i3;
        while (i15 < i6) {
            int iA = niiVar.a(i15);
            if (iA == i || iA == i2 || iA == i14 || iA == i11) {
                i4 = i15;
            } else {
                ngo ngoVarC = niiVar.c(i15);
                int[][] iArr6 = iArr5[i15];
                int i16 = i3;
                int i17 = i16;
                mcm mcmVar = r17;
                mcm mcmVar2 = mcmVar;
                while (i16 < ngoVarC.b) {
                    mcm mcmVarB = ngoVarC.b(i16);
                    int[] iArr7 = iArr6[i16];
                    int i18 = i3;
                    ?? r9 = mcmVar2;
                    while (i18 < mcmVarB.a) {
                        if (mti.g(iArr7[i18], nhsVar.R)) {
                            i5 = i15;
                            ?? nhqVar = new nhq(mcmVarB.a(i18), iArr7[i18]);
                            if (r9 == 0 || nhqVar.compareTo(r9) > 0) {
                                mcmVar = mcmVarB;
                                i17 = i18;
                                r9 = nhqVar;
                            }
                        } else {
                            i5 = i15;
                        }
                        i18++;
                        i15 = i5;
                        r9 = r9;
                    }
                    i16++;
                    mcmVar2 = r9;
                }
                i4 = i15;
                r6[i4] = mcmVar == null ? r17 : new nie(mcmVar, i17);
            }
            i15 = i4 + 1;
            iArr5 = iArr;
            i11 = 4;
            i14 = 3;
            i = 2;
            i2 = 1;
        }
        int i19 = niiVar.a;
        HashMap map = new HashMap();
        for (int i20 = i3; i20 < i19; i20++) {
            p(niiVar.c(i20), nhsVar, map);
        }
        p(niiVar.e, nhsVar, map);
        for (int i21 = i3; i21 < i19; i21++) {
            mcn mcnVar = (mcn) map.get(Integer.valueOf(niiVar.a(i21)));
            if (mcnVar != null) {
                ekgb ekgbVar = mcnVar.b;
                if (!ekgbVar.isEmpty()) {
                    ngo ngoVarC2 = niiVar.c(i21);
                    mcm mcmVar3 = mcnVar.a;
                    nie nieVar = ngoVarC2.a(mcmVar3) != -1 ? new nie(mcmVar3, eonc.j(ekgbVar)) : r17;
                    r6[i21] = nieVar;
                }
            }
        }
        for (int i22 = i3; i22 < i19; i22++) {
            ngo ngoVarC3 = niiVar.c(i22);
            SparseArray sparseArray = nhsVar.V;
            Map map2 = (Map) sparseArray.get(i22);
            if (map2 != null && map2.containsKey(ngoVarC3)) {
                Map map3 = (Map) sparseArray.get(i22);
                if ((map3 != null ? (nht) map3.get(ngoVarC3) : r17) != null) {
                    throw r17;
                }
                r6[i22] = r17;
            }
        }
        for (int i23 = i3; i23 < i6; i23++) {
            int iA2 = niiVar.a(i23);
            if (nhsVar.b(i23) || nhsVar.E.contains(Integer.valueOf(iA2))) {
                r6[i23] = r17;
            }
        }
        mee.g(this.h);
        ArrayList arrayList = new ArrayList();
        int i24 = i3;
        Object obj2 = r17;
        while (i24 < i6) {
            ?? r92 = r6[i24];
            if (r92 == 0 || r92.b.length <= 1) {
                obj = obj2;
                arrayList.add(obj);
            } else {
                int i25 = ekgb.d;
                ekfw ekfwVar = new ekfw();
                ekfwVar.h(new nha(0L, 0L));
                arrayList.add(ekfwVar);
                obj = obj2;
            }
            i24++;
            obj2 = obj;
        }
        long[][] jArr = new long[i6][];
        int i26 = i3;
        while (true) {
            j = -1;
            if (i26 >= i6) {
                break;
            }
            ?? r13 = r6[i26];
            if (r13 == 0) {
                jArr[i26] = new long[i3];
            } else {
                int[] iArr8 = r13.b;
                jArr[i26] = new long[iArr8.length];
                for (int i27 = 0; i27 < iArr8.length; i27++) {
                    long j3 = r13.a.a(iArr8[i27]).j;
                    long[] jArr2 = jArr[i26];
                    if (j3 == -1) {
                        j3 = 0;
                    }
                    jArr2[i27] = j3;
                }
                Arrays.sort(jArr[i26]);
            }
            i26++;
            i3 = 0;
        }
        int[] iArr9 = new int[i6];
        long[] jArr3 = new long[i6];
        for (int i28 = 0; i28 < i6; i28++) {
            long[] jArr4 = jArr[i28];
            jArr3[i28] = jArr4.length == 0 ? 0L : jArr4[0];
        }
        nhb.d(arrayList, jArr3);
        ekjo ekjoVarA = new ekml(ekno.a).b().a();
        int i29 = 0;
        nie[] nieVarArr2 = r6;
        while (i29 < i6) {
            int length2 = jArr[i29].length;
            if (length2 <= 1) {
                iArr4 = iArr9;
                j2 = j;
                nieVarArr = nieVarArr2;
            } else {
                double[] dArr = new double[length2];
                j2 = j;
                int i30 = 0;
                nie[] nieVarArr3 = nieVarArr2;
                while (true) {
                    long[] jArr5 = jArr[i29];
                    double dLog = 0.0d;
                    if (i30 >= jArr5.length) {
                        break;
                    }
                    nie[] nieVarArr4 = nieVarArr3;
                    int[] iArr10 = iArr9;
                    long j4 = jArr5[i30];
                    if (j4 != j2) {
                        dLog = Math.log(j4);
                    }
                    dArr[i30] = dLog;
                    i30++;
                    nieVarArr3 = nieVarArr4;
                    iArr9 = iArr10;
                }
                nieVarArr = nieVarArr3;
                iArr4 = iArr9;
                int i31 = length2 - 1;
                double d = dArr[i31] - dArr[0];
                int i32 = 0;
                while (i32 < i31) {
                    double d2 = dArr[i32];
                    i32++;
                    ekjoVarA.t(Double.valueOf(d == 0.0d ? 1.0d : (((d2 + dArr[i32]) * 0.5d) - dArr[0]) / d), Integer.valueOf(i29));
                }
            }
            i29++;
            nieVarArr2 = nieVarArr;
            iArr9 = iArr4;
            j = j2;
        }
        nie[] nieVarArr5 = nieVarArr2;
        int[] iArr11 = iArr9;
        ekgb ekgbVarN = ekgb.n(ekjoVarA.v());
        for (int i33 = 0; i33 < ekgbVarN.size(); i33++) {
            int iIntValue = ((Integer) ekgbVarN.get(i33)).intValue();
            int i34 = iArr11[iIntValue] + 1;
            iArr11[iIntValue] = i34;
            jArr3[iIntValue] = jArr[iIntValue][i34];
            nhb.d(arrayList, jArr3);
        }
        for (int i35 = 0; i35 < i6; i35++) {
            if (arrayList.get(i35) != null) {
                long j5 = jArr3[i35];
                jArr3[i35] = j5 + j5;
            }
        }
        nhb.d(arrayList, jArr3);
        ekfw ekfwVar2 = new ekfw();
        for (int i36 = 0; i36 < arrayList.size(); i36++) {
            ekfw ekfwVar3 = (ekfw) arrayList.get(i36);
            ekfwVar2.h(ekfwVar3 == null ? ekoe.a : ekfwVar3.g());
        }
        ekgb ekgbVarG = ekfwVar2.g();
        nif[] nifVarArr = new nif[i6];
        for (int i37 = 0; i37 < i6; i37++) {
            nie nieVar2 = nieVarArr5[i37];
            if (nieVar2 != null && (length = (iArr3 = nieVar2.b).length) != 0) {
                nifVarArr[i37] = length == 1 ? new nig(nieVar2.a, iArr3[0]) : new nhb(nieVar2.a, iArr3, (ekgb) ekgbVarG.get(i37));
            }
        }
        mtl[] mtlVarArr = new mtl[i6];
        for (int i38 = 0; i38 < i6; i38++) {
            mtlVarArr[i38] = (nhsVar.b(i38) || nhsVar.E.contains(Integer.valueOf(niiVar.a(i38))) || (niiVar.a(i38) != -2 && nifVarArr[i38] == null)) ? null : mtl.a;
        }
        boolean z6 = nhsVar.S;
        return Pair.create(mtlVarArr, nifVarArr);
    }

    @Override // defpackage.nim
    public final mtj d() {
        return this;
    }

    @Override // defpackage.nim
    public final void l() {
    }
}
