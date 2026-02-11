package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.MediaRecorder;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import androidx.camera.camera2.internal.compat.quirk.AspectRatioLegacyApi21Quirk;
import androidx.camera.camera2.internal.compat.quirk.ExtraCroppingQuirk;
import androidx.camera.camera2.internal.compat.quirk.ExtraSupportedSurfaceCombinationsQuirk;
import androidx.camera.camera2.internal.compat.quirk.Nexus4AndroidLTargetAspectRatioQuirk;
import androidx.car.app.model.Alert;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class asj {
    bmw a;
    List b;
    private final List c = new ArrayList();
    private final List d = new ArrayList();
    private final List e = new ArrayList();
    private final List f = new ArrayList();
    private final List g = new ArrayList();
    private final Map h;
    private final List i;
    private final List j;
    private final List k;
    private final String l;
    private final ali m;
    private final auy n;
    private final axa o;
    private final int p;
    private boolean q;
    private boolean r;
    private boolean s;
    private boolean t;
    private boolean u;
    private final aqs v;
    private final axo w;
    private final aqt x;
    private final arp y;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public asj(Context context, String str, avp avpVar, ali aliVar) throws azj, NumberFormatException {
        List listSingletonList;
        long[] jArr;
        int[] iArr;
        int length;
        new ArrayList();
        this.h = new HashMap();
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.k = new ArrayList();
        this.q = false;
        this.r = false;
        this.s = false;
        this.t = false;
        this.u = false;
        this.b = new ArrayList();
        this.w = new axo();
        lcg.i(str);
        this.l = str;
        this.m = aliVar;
        this.o = new axa();
        this.v = aqs.d(context);
        try {
            auy auyVarA = avpVar.a(str);
            this.n = auyVarA;
            Integer num = (Integer) auyVarA.c(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
            this.p = num != null ? num.intValue() : 2;
            int[] iArr2 = (int[]) auyVarA.c(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
            if (iArr2 != null) {
                for (int i : iArr2) {
                    if (i == 3) {
                        this.q = true;
                    } else if (i == 6) {
                        this.r = true;
                    } else if (Build.VERSION.SDK_INT >= 31 && i == 16) {
                        this.u = true;
                    }
                }
            }
            aqt aqtVar = new aqt(this.n);
            this.x = aqtVar;
            this.y = new arp(this.n);
            List list = this.c;
            int i2 = this.p;
            boolean z = this.q;
            boolean z2 = this.r;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            bmt bmtVar = new bmt();
            bmu bmuVar = bmu.MAXIMUM;
            bmu[] bmuVarArr = bmv.b;
            bmtVar.b(new bhp(1, bmuVar, 0L));
            arrayList2.add(bmtVar);
            bmt bmtVar2 = new bmt();
            bmtVar2.b(new bhp(3, bmuVar, 0L));
            arrayList2.add(bmtVar2);
            bmt bmtVar3 = new bmt();
            bmtVar3.b(new bhp(2, bmuVar, 0L));
            arrayList2.add(bmtVar3);
            bmt bmtVar4 = new bmt();
            bmu bmuVar2 = bmu.PREVIEW;
            bmtVar4.b(new bhp(1, bmuVar2, 0L));
            bmtVar4.b(new bhp(3, bmuVar, 0L));
            arrayList2.add(bmtVar4);
            bmt bmtVar5 = new bmt();
            bmtVar5.b(new bhp(2, bmuVar2, 0L));
            bmtVar5.b(new bhp(3, bmuVar, 0L));
            arrayList2.add(bmtVar5);
            bmt bmtVar6 = new bmt();
            bmtVar6.b(new bhp(1, bmuVar2, 0L));
            bmtVar6.b(new bhp(1, bmuVar2, 0L));
            arrayList2.add(bmtVar6);
            bmt bmtVar7 = new bmt();
            bmtVar7.b(new bhp(1, bmuVar2, 0L));
            bmtVar7.b(new bhp(2, bmuVar2, 0L));
            arrayList2.add(bmtVar7);
            bmt bmtVar8 = new bmt();
            bmtVar8.b(new bhp(1, bmuVar2, 0L));
            bmtVar8.b(new bhp(2, bmuVar2, 0L));
            int i3 = 3;
            bmtVar8.b(new bhp(3, bmuVar, 0L));
            arrayList2.add(bmtVar8);
            arrayList.addAll(arrayList2);
            if (i2 == 0 || i2 == 4 || i2 == 1) {
                ArrayList arrayList3 = new ArrayList();
                bmt bmtVar9 = new bmt();
                bmtVar9.b(new bhp(1, bmuVar2, 0L));
                bmu bmuVar3 = bmu.RECORD;
                bmtVar9.b(new bhp(1, bmuVar3, 0L));
                arrayList3.add(bmtVar9);
                bmt bmtVar10 = new bmt();
                bmtVar10.b(new bhp(1, bmuVar2, 0L));
                bmtVar10.b(new bhp(2, bmuVar3, 0L));
                arrayList3.add(bmtVar10);
                bmt bmtVar11 = new bmt();
                bmtVar11.b(new bhp(2, bmuVar2, 0L));
                bmtVar11.b(new bhp(2, bmuVar3, 0L));
                arrayList3.add(bmtVar11);
                bmt bmtVar12 = new bmt();
                bmtVar12.b(new bhp(1, bmuVar2, 0L));
                bmtVar12.b(new bhp(1, bmuVar3, 0L));
                bmtVar12.b(new bhp(3, bmuVar3, 0L));
                arrayList3.add(bmtVar12);
                bmt bmtVar13 = new bmt();
                bmtVar13.b(new bhp(1, bmuVar2, 0L));
                bmtVar13.b(new bhp(2, bmuVar3, 0L));
                bmtVar13.b(new bhp(3, bmuVar3, 0L));
                arrayList3.add(bmtVar13);
                bmt bmtVar14 = new bmt();
                bmtVar14.b(new bhp(2, bmuVar2, 0L));
                bmtVar14.b(new bhp(2, bmuVar2, 0L));
                i3 = 3;
                bmtVar14.b(new bhp(3, bmuVar, 0L));
                arrayList3.add(bmtVar14);
                arrayList.addAll(arrayList3);
            } else if (i2 == 3) {
                i2 = 3;
                ArrayList arrayList32 = new ArrayList();
                bmt bmtVar92 = new bmt();
                bmtVar92.b(new bhp(1, bmuVar2, 0L));
                bmu bmuVar32 = bmu.RECORD;
                bmtVar92.b(new bhp(1, bmuVar32, 0L));
                arrayList32.add(bmtVar92);
                bmt bmtVar102 = new bmt();
                bmtVar102.b(new bhp(1, bmuVar2, 0L));
                bmtVar102.b(new bhp(2, bmuVar32, 0L));
                arrayList32.add(bmtVar102);
                bmt bmtVar112 = new bmt();
                bmtVar112.b(new bhp(2, bmuVar2, 0L));
                bmtVar112.b(new bhp(2, bmuVar32, 0L));
                arrayList32.add(bmtVar112);
                bmt bmtVar122 = new bmt();
                bmtVar122.b(new bhp(1, bmuVar2, 0L));
                bmtVar122.b(new bhp(1, bmuVar32, 0L));
                bmtVar122.b(new bhp(3, bmuVar32, 0L));
                arrayList32.add(bmtVar122);
                bmt bmtVar132 = new bmt();
                bmtVar132.b(new bhp(1, bmuVar2, 0L));
                bmtVar132.b(new bhp(2, bmuVar32, 0L));
                bmtVar132.b(new bhp(3, bmuVar32, 0L));
                arrayList32.add(bmtVar132);
                bmt bmtVar142 = new bmt();
                bmtVar142.b(new bhp(2, bmuVar2, 0L));
                bmtVar142.b(new bhp(2, bmuVar2, 0L));
                i3 = 3;
                bmtVar142.b(new bhp(3, bmuVar, 0L));
                arrayList32.add(bmtVar142);
                arrayList.addAll(arrayList32);
            }
            if (i2 == 1) {
                ArrayList arrayList4 = new ArrayList();
                bmt bmtVar15 = new bmt();
                bmtVar15.b(new bhp(1, bmuVar2, 0L));
                bmtVar15.b(new bhp(1, bmuVar, 0L));
                arrayList4.add(bmtVar15);
                bmt bmtVar16 = new bmt();
                bmtVar16.b(new bhp(1, bmuVar2, 0L));
                bmtVar16.b(new bhp(2, bmuVar, 0L));
                arrayList4.add(bmtVar16);
                bmt bmtVar17 = new bmt();
                bmtVar17.b(new bhp(2, bmuVar2, 0L));
                bmtVar17.b(new bhp(2, bmuVar, 0L));
                arrayList4.add(bmtVar17);
                bmt bmtVar18 = new bmt();
                bmtVar18.b(new bhp(1, bmuVar2, 0L));
                bmtVar18.b(new bhp(1, bmuVar2, 0L));
                bmtVar18.b(new bhp(3, bmuVar, 0L));
                arrayList4.add(bmtVar18);
                bmt bmtVar19 = new bmt();
                bmu bmuVar4 = bmu.VGA;
                bmtVar19.b(new bhp(2, bmuVar4, 0L));
                bmtVar19.b(new bhp(1, bmuVar2, 0L));
                bmtVar19.b(new bhp(2, bmuVar, 0L));
                arrayList4.add(bmtVar19);
                bmt bmtVar20 = new bmt();
                bmtVar20.b(new bhp(2, bmuVar4, 0L));
                bmtVar20.b(new bhp(2, bmuVar2, 0L));
                bmtVar20.b(new bhp(2, bmuVar, 0L));
                arrayList4.add(bmtVar20);
                arrayList.addAll(arrayList4);
            } else if (i2 == i3) {
                i2 = 3;
                ArrayList arrayList42 = new ArrayList();
                bmt bmtVar152 = new bmt();
                bmtVar152.b(new bhp(1, bmuVar2, 0L));
                bmtVar152.b(new bhp(1, bmuVar, 0L));
                arrayList42.add(bmtVar152);
                bmt bmtVar162 = new bmt();
                bmtVar162.b(new bhp(1, bmuVar2, 0L));
                bmtVar162.b(new bhp(2, bmuVar, 0L));
                arrayList42.add(bmtVar162);
                bmt bmtVar172 = new bmt();
                bmtVar172.b(new bhp(2, bmuVar2, 0L));
                bmtVar172.b(new bhp(2, bmuVar, 0L));
                arrayList42.add(bmtVar172);
                bmt bmtVar182 = new bmt();
                bmtVar182.b(new bhp(1, bmuVar2, 0L));
                bmtVar182.b(new bhp(1, bmuVar2, 0L));
                bmtVar182.b(new bhp(3, bmuVar, 0L));
                arrayList42.add(bmtVar182);
                bmt bmtVar192 = new bmt();
                bmu bmuVar42 = bmu.VGA;
                bmtVar192.b(new bhp(2, bmuVar42, 0L));
                bmtVar192.b(new bhp(1, bmuVar2, 0L));
                bmtVar192.b(new bhp(2, bmuVar, 0L));
                arrayList42.add(bmtVar192);
                bmt bmtVar202 = new bmt();
                bmtVar202.b(new bhp(2, bmuVar42, 0L));
                bmtVar202.b(new bhp(2, bmuVar2, 0L));
                bmtVar202.b(new bhp(2, bmuVar, 0L));
                arrayList42.add(bmtVar202);
                arrayList.addAll(arrayList42);
            }
            if (z) {
                ArrayList arrayList5 = new ArrayList();
                bmt bmtVar21 = new bmt();
                bmtVar21.b(new bhp(5, bmuVar, 0L));
                arrayList5.add(bmtVar21);
                bmt bmtVar22 = new bmt();
                bmtVar22.b(new bhp(1, bmuVar2, 0L));
                bmtVar22.b(new bhp(5, bmuVar, 0L));
                arrayList5.add(bmtVar22);
                bmt bmtVar23 = new bmt();
                bmtVar23.b(new bhp(2, bmuVar2, 0L));
                bmtVar23.b(new bhp(5, bmuVar, 0L));
                arrayList5.add(bmtVar23);
                bmt bmtVar24 = new bmt();
                bmtVar24.b(new bhp(1, bmuVar2, 0L));
                bmtVar24.b(new bhp(1, bmuVar2, 0L));
                bmtVar24.b(new bhp(5, bmuVar, 0L));
                arrayList5.add(bmtVar24);
                bmt bmtVar25 = new bmt();
                bmtVar25.b(new bhp(1, bmuVar2, 0L));
                bmtVar25.b(new bhp(2, bmuVar2, 0L));
                bmtVar25.b(new bhp(5, bmuVar, 0L));
                arrayList5.add(bmtVar25);
                bmt bmtVar26 = new bmt();
                bmtVar26.b(new bhp(2, bmuVar2, 0L));
                bmtVar26.b(new bhp(2, bmuVar2, 0L));
                bmtVar26.b(new bhp(5, bmuVar, 0L));
                arrayList5.add(bmtVar26);
                bmt bmtVar27 = new bmt();
                bmtVar27.b(new bhp(1, bmuVar2, 0L));
                bmtVar27.b(new bhp(3, bmuVar, 0L));
                bmtVar27.b(new bhp(5, bmuVar, 0L));
                arrayList5.add(bmtVar27);
                bmt bmtVar28 = new bmt();
                bmtVar28.b(new bhp(2, bmuVar2, 0L));
                bmtVar28.b(new bhp(3, bmuVar, 0L));
                bmtVar28.b(new bhp(5, bmuVar, 0L));
                arrayList5.add(bmtVar28);
                arrayList.addAll(arrayList5);
            }
            if (z2 && i2 == 0) {
                ArrayList arrayList6 = new ArrayList();
                bmt bmtVar29 = new bmt();
                bmtVar29.b(new bhp(1, bmuVar2, 0L));
                bmtVar29.b(new bhp(1, bmuVar, 0L));
                arrayList6.add(bmtVar29);
                bmt bmtVar30 = new bmt();
                bmtVar30.b(new bhp(1, bmuVar2, 0L));
                bmtVar30.b(new bhp(2, bmuVar, 0L));
                arrayList6.add(bmtVar30);
                bmt bmtVar31 = new bmt();
                bmtVar31.b(new bhp(2, bmuVar2, 0L));
                bmtVar31.b(new bhp(2, bmuVar, 0L));
                arrayList6.add(bmtVar31);
                arrayList.addAll(arrayList6);
            }
            if (i2 == 3) {
                ArrayList arrayList7 = new ArrayList();
                bmt bmtVar32 = new bmt();
                bmtVar32.b(new bhp(1, bmuVar2, 0L));
                bmu bmuVar5 = bmu.VGA;
                bmtVar32.b(new bhp(1, bmuVar5, 0L));
                bmtVar32.b(new bhp(2, bmuVar, 0L));
                bmtVar32.b(new bhp(5, bmuVar, 0L));
                arrayList7.add(bmtVar32);
                bmt bmtVar33 = new bmt();
                bmtVar33.b(new bhp(1, bmuVar2, 0L));
                bmtVar33.b(new bhp(1, bmuVar5, 0L));
                bmtVar33.b(new bhp(3, bmuVar, 0L));
                bmtVar33.b(new bhp(5, bmuVar, 0L));
                arrayList7.add(bmtVar33);
                arrayList.addAll(arrayList7);
            }
            list.addAll(arrayList);
            List list2 = this.c;
            axa axaVar = this.o;
            String str2 = this.l;
            if (axaVar.a == null) {
                listSingletonList = new ArrayList();
            } else if (ExtraSupportedSurfaceCombinationsQuirk.a()) {
                listSingletonList = new ArrayList();
                if (str2.equals("1")) {
                    listSingletonList.add(ExtraSupportedSurfaceCombinationsQuirk.a);
                }
            } else {
                listSingletonList = (ExtraSupportedSurfaceCombinationsQuirk.b() || ExtraSupportedSurfaceCombinationsQuirk.c()) ? Collections.singletonList(ExtraSupportedSurfaceCombinationsQuirk.b) : Collections.EMPTY_LIST;
            }
            list2.addAll(listSingletonList);
            if (this.u) {
                List list3 = this.d;
                ArrayList arrayList8 = new ArrayList();
                bmt bmtVar34 = new bmt();
                bmu bmuVar6 = bmu.ULTRA_MAXIMUM;
                bmtVar34.b(new bhp(2, bmuVar6, 0L));
                bmtVar34.b(new bhp(1, bmuVar2, 0L));
                bmu bmuVar7 = bmu.RECORD;
                bmtVar34.b(new bhp(1, bmuVar7, 0L));
                arrayList8.add(bmtVar34);
                bmt bmtVar35 = new bmt();
                bmtVar35.b(new bhp(3, bmuVar6, 0L));
                bmtVar35.b(new bhp(1, bmuVar2, 0L));
                bmtVar35.b(new bhp(1, bmuVar7, 0L));
                arrayList8.add(bmtVar35);
                bmt bmtVar36 = new bmt();
                bmtVar36.b(new bhp(5, bmuVar6, 0L));
                bmtVar36.b(new bhp(1, bmuVar2, 0L));
                bmtVar36.b(new bhp(1, bmuVar7, 0L));
                arrayList8.add(bmtVar36);
                bmt bmtVar37 = new bmt();
                bmtVar37.b(new bhp(2, bmuVar6, 0L));
                bmtVar37.b(new bhp(1, bmuVar2, 0L));
                bmtVar37.b(new bhp(3, bmuVar, 0L));
                arrayList8.add(bmtVar37);
                bmt bmtVar38 = new bmt();
                bmtVar38.b(new bhp(3, bmuVar6, 0L));
                bmtVar38.b(new bhp(1, bmuVar2, 0L));
                bmtVar38.b(new bhp(3, bmuVar, 0L));
                arrayList8.add(bmtVar38);
                bmt bmtVar39 = new bmt();
                bmtVar39.b(new bhp(5, bmuVar6, 0L));
                bmtVar39.b(new bhp(1, bmuVar2, 0L));
                bmtVar39.b(new bhp(3, bmuVar, 0L));
                arrayList8.add(bmtVar39);
                bmt bmtVar40 = new bmt();
                bmtVar40.b(new bhp(2, bmuVar6, 0L));
                bmtVar40.b(new bhp(1, bmuVar2, 0L));
                bmtVar40.b(new bhp(2, bmuVar, 0L));
                arrayList8.add(bmtVar40);
                bmt bmtVar41 = new bmt();
                bmtVar41.b(new bhp(3, bmuVar6, 0L));
                bmtVar41.b(new bhp(1, bmuVar2, 0L));
                bmtVar41.b(new bhp(2, bmuVar, 0L));
                arrayList8.add(bmtVar41);
                bmt bmtVar42 = new bmt();
                bmtVar42.b(new bhp(5, bmuVar6, 0L));
                bmtVar42.b(new bhp(1, bmuVar2, 0L));
                bmtVar42.b(new bhp(2, bmuVar, 0L));
                arrayList8.add(bmtVar42);
                bmt bmtVar43 = new bmt();
                bmtVar43.b(new bhp(2, bmuVar6, 0L));
                bmtVar43.b(new bhp(1, bmuVar2, 0L));
                bmtVar43.b(new bhp(5, bmuVar, 0L));
                arrayList8.add(bmtVar43);
                bmt bmtVar44 = new bmt();
                bmtVar44.b(new bhp(3, bmuVar6, 0L));
                bmtVar44.b(new bhp(1, bmuVar2, 0L));
                bmtVar44.b(new bhp(5, bmuVar, 0L));
                arrayList8.add(bmtVar44);
                bmt bmtVar45 = new bmt();
                bmtVar45.b(new bhp(5, bmuVar6, 0L));
                bmtVar45.b(new bhp(1, bmuVar2, 0L));
                bmtVar45.b(new bhp(5, bmuVar, 0L));
                arrayList8.add(bmtVar45);
                list3.addAll(arrayList8);
            }
            boolean zHasSystemFeature = context.getPackageManager().hasSystemFeature("android.hardware.camera.concurrent");
            this.s = zHasSystemFeature;
            if (zHasSystemFeature) {
                List list4 = this.e;
                ArrayList arrayList9 = new ArrayList();
                bmt bmtVar46 = new bmt();
                bmu bmuVar8 = bmu.S1440P_4_3;
                bmtVar46.b(new bhp(2, bmuVar8, 0L));
                arrayList9.add(bmtVar46);
                bmt bmtVar47 = new bmt();
                bmtVar47.b(new bhp(1, bmuVar8, 0L));
                arrayList9.add(bmtVar47);
                bmt bmtVar48 = new bmt();
                bmtVar48.b(new bhp(3, bmuVar8, 0L));
                arrayList9.add(bmtVar48);
                bmt bmtVar49 = new bmt();
                bmu bmuVar9 = bmu.S720P_16_9;
                bmtVar49.b(new bhp(2, bmuVar9, 0L));
                bmtVar49.b(new bhp(3, bmuVar8, 0L));
                arrayList9.add(bmtVar49);
                bmt bmtVar50 = new bmt();
                bmtVar50.b(new bhp(1, bmuVar9, 0L));
                bmtVar50.b(new bhp(3, bmuVar8, 0L));
                arrayList9.add(bmtVar50);
                bmt bmtVar51 = new bmt();
                bmtVar51.b(new bhp(2, bmuVar9, 0L));
                bmtVar51.b(new bhp(2, bmuVar8, 0L));
                arrayList9.add(bmtVar51);
                bmt bmtVar52 = new bmt();
                bmtVar52.b(new bhp(2, bmuVar9, 0L));
                bmtVar52.b(new bhp(1, bmuVar8, 0L));
                arrayList9.add(bmtVar52);
                bmt bmtVar53 = new bmt();
                bmtVar53.b(new bhp(1, bmuVar9, 0L));
                bmtVar53.b(new bhp(2, bmuVar8, 0L));
                arrayList9.add(bmtVar53);
                bmt bmtVar54 = new bmt();
                bmtVar54.b(new bhp(1, bmuVar9, 0L));
                bmtVar54.b(new bhp(1, bmuVar8, 0L));
                arrayList9.add(bmtVar54);
                list4.addAll(arrayList9);
            }
            if (aqtVar.c) {
                List list5 = this.i;
                ArrayList arrayList10 = new ArrayList();
                bmt bmtVar55 = new bmt();
                bmtVar55.b(new bhp(1, bmuVar, 0L));
                arrayList10.add(bmtVar55);
                bmt bmtVar56 = new bmt();
                bmtVar56.b(new bhp(2, bmuVar, 0L));
                arrayList10.add(bmtVar56);
                bmt bmtVar57 = new bmt();
                bmtVar57.b(new bhp(1, bmuVar2, 0L));
                bmtVar57.b(new bhp(3, bmuVar, 0L));
                arrayList10.add(bmtVar57);
                bmt bmtVar58 = new bmt();
                bmtVar58.b(new bhp(1, bmuVar2, 0L));
                bmtVar58.b(new bhp(2, bmuVar, 0L));
                arrayList10.add(bmtVar58);
                bmt bmtVar59 = new bmt();
                bmtVar59.b(new bhp(2, bmuVar2, 0L));
                bmtVar59.b(new bhp(2, bmuVar, 0L));
                arrayList10.add(bmtVar59);
                bmt bmtVar60 = new bmt();
                bmtVar60.b(new bhp(1, bmuVar2, 0L));
                bmu bmuVar10 = bmu.RECORD;
                bmtVar60.b(new bhp(1, bmuVar10, 0L));
                arrayList10.add(bmtVar60);
                bmt bmtVar61 = new bmt();
                bmtVar61.b(new bhp(1, bmuVar2, 0L));
                bmtVar61.b(new bhp(1, bmuVar10, 0L));
                bmtVar61.b(new bhp(2, bmuVar10, 0L));
                arrayList10.add(bmtVar61);
                bmt bmtVar62 = new bmt();
                bmtVar62.b(new bhp(1, bmuVar2, 0L));
                bmtVar62.b(new bhp(1, bmuVar10, 0L));
                bmtVar62.b(new bhp(3, bmuVar10, 0L));
                arrayList10.add(bmtVar62);
                list5.addAll(arrayList10);
            }
            auy auyVar = this.n;
            bjo bjoVar = ash.a;
            boolean z3 = (Build.VERSION.SDK_INT < 33 || (jArr = (long[]) auyVar.c(CameraCharacteristics.SCALER_AVAILABLE_STREAM_USE_CASES)) == null || jArr.length == 0) ? false : true;
            this.t = z3;
            if (z3 && Build.VERSION.SDK_INT >= 33) {
                List list6 = this.k;
                ArrayList arrayList11 = new ArrayList();
                bmt bmtVar63 = new bmt();
                bmu bmuVar11 = bmu.S1440P_4_3;
                bmtVar63.b(new bhp(1, bmuVar11, 4L));
                arrayList11.add(bmtVar63);
                bmt bmtVar64 = new bmt();
                bmtVar64.b(new bhp(2, bmuVar11, 4L));
                arrayList11.add(bmtVar64);
                bmt bmtVar65 = new bmt();
                bmu bmuVar12 = bmu.RECORD;
                bmtVar65.b(new bhp(1, bmuVar12, 3L));
                arrayList11.add(bmtVar65);
                bmt bmtVar66 = new bmt();
                bmtVar66.b(new bhp(2, bmuVar12, 3L));
                arrayList11.add(bmtVar66);
                bmt bmtVar67 = new bmt();
                bmtVar67.b(new bhp(3, bmuVar, 2L));
                arrayList11.add(bmtVar67);
                bmt bmtVar68 = new bmt();
                bmtVar68.b(new bhp(2, bmuVar, 2L));
                arrayList11.add(bmtVar68);
                bmt bmtVar69 = new bmt();
                bmtVar69.b(new bhp(1, bmuVar2, 1L));
                bmtVar69.b(new bhp(3, bmuVar, 2L));
                arrayList11.add(bmtVar69);
                bmt bmtVar70 = new bmt();
                bmtVar70.b(new bhp(1, bmuVar2, 1L));
                bmtVar70.b(new bhp(2, bmuVar, 2L));
                arrayList11.add(bmtVar70);
                bmt bmtVar71 = new bmt();
                bmtVar71.b(new bhp(1, bmuVar2, 1L));
                bmtVar71.b(new bhp(1, bmuVar12, 3L));
                arrayList11.add(bmtVar71);
                bmt bmtVar72 = new bmt();
                bmtVar72.b(new bhp(1, bmuVar2, 1L));
                bmtVar72.b(new bhp(2, bmuVar12, 3L));
                arrayList11.add(bmtVar72);
                bmt bmtVar73 = new bmt();
                bmtVar73.b(new bhp(1, bmuVar2, 1L));
                bmtVar73.b(new bhp(2, bmuVar2, 1L));
                arrayList11.add(bmtVar73);
                bmt bmtVar74 = new bmt();
                bmtVar74.b(new bhp(1, bmuVar2, 1L));
                bmtVar74.b(new bhp(1, bmuVar12, 3L));
                bmtVar74.b(new bhp(3, bmuVar12, 2L));
                arrayList11.add(bmtVar74);
                bmt bmtVar75 = new bmt();
                bmtVar75.b(new bhp(1, bmuVar2, 1L));
                bmtVar75.b(new bhp(2, bmuVar12, 3L));
                bmtVar75.b(new bhp(3, bmuVar12, 2L));
                arrayList11.add(bmtVar75);
                bmt bmtVar76 = new bmt();
                bmtVar76.b(new bhp(1, bmuVar2, 1L));
                bmtVar76.b(new bhp(2, bmuVar2, 1L));
                bmtVar76.b(new bhp(3, bmuVar, 2L));
                arrayList11.add(bmtVar76);
                list6.addAll(arrayList11);
            }
            auy auyVar2 = this.n;
            if (Build.VERSION.SDK_INT >= 33 && (iArr = (int[]) auyVar2.c(CameraCharacteristics.CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES)) != null && (length = iArr.length) != 0) {
                int i4 = 0;
                while (true) {
                    if (i4 >= length) {
                        break;
                    }
                    if (iArr[i4] != 2) {
                        i4++;
                    } else if (Build.VERSION.SDK_INT >= 33) {
                        List list7 = this.f;
                        ArrayList arrayList12 = new ArrayList();
                        bmt bmtVar77 = new bmt();
                        bmu bmuVar13 = bmu.S1440P_4_3;
                        bmtVar77.b(new bhp(1, bmuVar13, 0L));
                        arrayList12.add(bmtVar77);
                        bmt bmtVar78 = new bmt();
                        bmtVar78.b(new bhp(2, bmuVar13, 0L));
                        arrayList12.add(bmtVar78);
                        bmt bmtVar79 = new bmt();
                        bmtVar79.b(new bhp(1, bmuVar13, 0L));
                        bmtVar79.b(new bhp(3, bmuVar, 0L));
                        arrayList12.add(bmtVar79);
                        bmt bmtVar80 = new bmt();
                        bmtVar80.b(new bhp(2, bmuVar13, 0L));
                        bmtVar80.b(new bhp(3, bmuVar, 0L));
                        arrayList12.add(bmtVar80);
                        bmt bmtVar81 = new bmt();
                        bmtVar81.b(new bhp(1, bmuVar13, 0L));
                        bmtVar81.b(new bhp(2, bmuVar, 0L));
                        arrayList12.add(bmtVar81);
                        bmt bmtVar82 = new bmt();
                        bmtVar82.b(new bhp(2, bmuVar13, 0L));
                        bmtVar82.b(new bhp(2, bmuVar, 0L));
                        arrayList12.add(bmtVar82);
                        bmt bmtVar83 = new bmt();
                        bmtVar83.b(new bhp(1, bmuVar2, 0L));
                        bmtVar83.b(new bhp(1, bmuVar13, 0L));
                        arrayList12.add(bmtVar83);
                        bmt bmtVar84 = new bmt();
                        bmtVar84.b(new bhp(2, bmuVar2, 0L));
                        bmtVar84.b(new bhp(1, bmuVar13, 0L));
                        arrayList12.add(bmtVar84);
                        bmt bmtVar85 = new bmt();
                        bmtVar85.b(new bhp(1, bmuVar2, 0L));
                        bmtVar85.b(new bhp(2, bmuVar13, 0L));
                        arrayList12.add(bmtVar85);
                        bmt bmtVar86 = new bmt();
                        bmtVar86.b(new bhp(2, bmuVar2, 0L));
                        bmtVar86.b(new bhp(2, bmuVar13, 0L));
                        arrayList12.add(bmtVar86);
                        list7.addAll(arrayList12);
                    }
                }
            }
            l();
        } catch (aub e) {
            throw new azj(e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int f(int i, Size size, boolean z) {
        boolean z2;
        if (!z) {
            z2 = true;
        } else if (i == 34) {
            i = 34;
            z2 = true;
        } else {
            z2 = false;
        }
        lcg.c(z2);
        if (!z) {
            try {
                return (int) (1.0E9d / ((StreamConfigurationMap) this.n.c(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP)).getOutputMinFrameDuration(i, size));
            } catch (Exception unused) {
                return 0;
            }
        }
        arp arpVar = this.y;
        size.getClass();
        List listA = arpVar.a(size);
        if (true == listA.isEmpty()) {
            listA = null;
        }
        if (listA == null) {
            Objects.toString(size);
            bbs.f("HighSpeedResolver", "No supported high speed  fps for ".concat(size.toString()));
            return 0;
        }
        Iterator it = listA.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Integer num = (Integer) ((Range) it.next()).getUpper();
        while (it.hasNext()) {
            Integer num2 = (Integer) ((Range) it.next()).getUpper();
            if (num.compareTo(num2) < 0) {
                num = num2;
            }
        }
        num.getClass();
        return num.intValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static int g(Range range, Range range2) {
        boolean z = false;
        if (!range.contains((Range) range2.getUpper()) && !range.contains((Range) range2.getLower())) {
            z = true;
        }
        lcg.d(z, "Ranges must not intersect");
        return ((Integer) range.getLower()).intValue() > ((Integer) range2.getUpper()).intValue() ? ((Integer) range.getLower()).intValue() - ((Integer) range2.getUpper()).intValue() : ((Integer) range2.getLower()).intValue() - ((Integer) range.getUpper()).intValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static int h(Range range) {
        return (((Integer) range.getUpper()).intValue() - ((Integer) range.getLower()).intValue()) + 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int i(int i, int i2, Size size, boolean z) {
        return Math.min(i, f(i2, size, z));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Pair j(asi asiVar, List list, List list2, List list3, List list4, int i, Map map, Map map2) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            bha bhaVar = (bha) it.next();
            arrayList.add(bhaVar.h());
            if (map != null) {
                map.put(Integer.valueOf(arrayList.size() - 1), bhaVar);
            }
        }
        for (int i2 = 0; i2 < list2.size(); i2++) {
            Size size = (Size) list2.get(i2);
            bni bniVar = (bni) list3.get(((Integer) list4.get(i2)).intValue());
            int iA = bniVar.a();
            arrayList.add(bmv.e(iA, size, a(iA), 2));
            if (map2 != null) {
                map2.put(Integer.valueOf(arrayList.size() - 1), bniVar);
            }
            i = i(i, bniVar.a(), size, ((alh) asiVar).e);
        }
        return new Pair(arrayList, Integer.valueOf(i));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:154:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x053e  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x086b  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x08a0  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x0921  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x0928  */
    /* JADX WARN: Removed duplicated region for block: B:468:0x042c A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v67, types: [fcvo] */
    /* JADX WARN: Type inference failed for: r2v15, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r31v0, types: [asj] */
    /* JADX WARN: Type inference failed for: r34v0, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r37v0, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r3v51, types: [bjq, bma] */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.util.HashMap, java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v17, types: [bjq, bma] */
    /* JADX WARN: Type inference failed for: r5v35, types: [bjq, bma] */
    /* JADX WARN: Type inference failed for: r5v41, types: [bjq, bma] */
    /* JADX WARN: Type inference failed for: r7v18, types: [bmr] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Pair k(asi asiVar, List list, Map map, List list2, List list3, Map map2) {
        ArrayList arrayList;
        boolean z;
        String str;
        HashMap map3;
        HashMap map4;
        ArrayList arrayList2;
        List list4;
        HashMap map5;
        String str2;
        boolean z2;
        HashMap map6;
        List list5;
        Range range;
        int i;
        String str3;
        List list6;
        List list7;
        List list8;
        Range range2;
        int i2;
        HashMap map7;
        boolean z3;
        boolean z4;
        Range[] rangeArr;
        int i3;
        Range range3;
        int iH;
        List list9;
        long[] jArr;
        Size sizeH;
        Size sizeB;
        asi asiVar2 = asiVar;
        List<bni> list10 = list2;
        Objects.toString(asiVar2);
        bbs.a("SupportedSurfaceCombination", "resolveSpecsBySource: featureSettings = ".concat(asiVar2.toString()));
        ArrayList arrayList3 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList3.add(((bha) it.next()).h());
        }
        bnv bnvVar = new bnv();
        for (bni bniVar : map.keySet()) {
            List list11 = (List) map.get(bniVar);
            lcg.b((list11 == null || list11.isEmpty()) ? false : true, a.h(bniVar, "No available output size is found for ", "."));
            Size size = (Size) Collections.min(list11, bnvVar);
            int iA = bniVar.a();
            arrayList3.add(bmv.e(iA, size, a(iA), 2));
        }
        String str4 = "No supported surface combination is found for camera device - Id : ";
        if (!c(asiVar2, arrayList3)) {
            throw new IllegalArgumentException("No supported surface combination is found for camera device - Id : " + this.l + ".  May be attempting to bind too many use cases. Existing surfaces: " + list + ". New configs: " + list10 + ". Feature settings: " + asiVar2);
        }
        ?? map8 = new HashMap();
        for (bni bniVar2 : map.keySet()) {
            ArrayList arrayList4 = new ArrayList();
            HashMap map9 = new HashMap();
            List<Size> list12 = (List) map.get(bniVar2);
            list12.getClass();
            for (Size size2 : list12) {
                int iA2 = bniVar2.a();
                alh alhVar = (alh) asiVar2;
                Range range4 = alhVar.g;
                bmu bmuVar = ((bhp) bmv.e(iA2, size2, a(iA2), 2)).a;
                int iF = range4 != null ? f(iA2, size2, alhVar.e) : Alert.DURATION_SHOW_INDEFINITELY;
                Set hashSet = (Set) map9.get(bmuVar);
                if (hashSet == null) {
                    hashSet = new HashSet();
                    map9.put(bmuVar, hashSet);
                }
                Integer numValueOf = Integer.valueOf(iF);
                if (!hashSet.contains(numValueOf)) {
                    arrayList4.add(size2);
                    hashSet.add(numValueOf);
                }
                asiVar2 = asiVar;
            }
            map8.put(bniVar2, arrayList4);
            asiVar2 = asiVar;
        }
        ArrayList arrayList5 = new ArrayList();
        Iterator it2 = list3.iterator();
        while (it2.hasNext()) {
            bni bniVar3 = (bni) list10.get(((Integer) it2.next()).intValue());
            List<Size> list13 = (List) map8.get(bniVar3);
            int iA3 = bniVar3.a();
            Rational rational = ((((Nexus4AndroidLTargetAspectRatioQuirk) awv.a(Nexus4AndroidLTargetAspectRatioQuirk.class)) == null && ((AspectRatioLegacyApi21Quirk) awt.a(this.n).a(AspectRatioLegacyApi21Quirk.class)) == null) || (sizeH = a(256).h(256)) == null) ? null : new Rational(sizeH.getWidth(), sizeH.getHeight());
            if (rational != null) {
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = new ArrayList();
                for (Size size3 : list13) {
                    if (bno.a(size3, rational)) {
                        arrayList6.add(size3);
                    } else {
                        arrayList7.add(size3);
                    }
                }
                arrayList7.addAll(0, arrayList6);
                list13 = arrayList7;
            }
            axo axoVar = this.w;
            int iD = bmv.d(iA3);
            if (axoVar.a != null && (sizeB = ExtraCroppingQuirk.b(iD)) != null) {
                ArrayList arrayList8 = new ArrayList();
                arrayList8.add(sizeB);
                for (Size size4 : list13) {
                    if (!size4.equals(sizeB)) {
                        arrayList8.add(size4);
                    }
                }
                list13 = arrayList8;
            }
            arrayList5.add(list13);
        }
        alh alhVar2 = (alh) asiVar;
        boolean z5 = alhVar2.e;
        if (!z5) {
            Iterator it3 = arrayList5.iterator();
            int size5 = 1;
            while (it3.hasNext()) {
                size5 *= ((List) it3.next()).size();
            }
            if (size5 == 0) {
                throw new IllegalArgumentException("Failed to find supported resolutions.");
            }
            ArrayList arrayList9 = new ArrayList();
            for (int i4 = 0; i4 < size5; i4++) {
                arrayList9.add(new ArrayList());
            }
            int size6 = size5 / ((List) arrayList5.get(0)).size();
            int i5 = size5;
            for (int i6 = 0; i6 < arrayList5.size(); i6++) {
                List list14 = (List) arrayList5.get(i6);
                for (int i7 = 0; i7 < size5; i7++) {
                    ((List) arrayList9.get(i7)).add((Size) list14.get((i7 % i5) / size6));
                }
                if (i6 < arrayList5.size() - 1) {
                    i5 = size6;
                    size6 /= ((List) arrayList5.get(i6 + 1)).size();
                }
            }
            arrayList = arrayList9;
        } else if (arrayList5.isEmpty()) {
            arrayList = fcvo.a;
        } else {
            List<Size> listD = arp.d(arrayList5);
            ArrayList arrayList10 = new ArrayList(fcva.p(listD, 10));
            for (Size size7 : listD) {
                int size8 = arrayList5.size();
                ArrayList arrayList11 = new ArrayList(size8);
                for (int i8 = 0; i8 < size8; i8++) {
                    arrayList11.add(size7);
                }
                arrayList10.add(arrayList11);
            }
            arrayList = arrayList10;
        }
        HashMap map10 = new HashMap();
        HashMap map11 = new HashMap();
        HashMap map12 = new HashMap();
        HashMap map13 = new HashMap();
        bjo bjoVar = ash.a;
        Iterator it4 = list.iterator();
        while (true) {
            if (it4.hasNext()) {
                bha bhaVar = (bha) it4.next();
                if (ash.d(bhaVar.f(), (bnk) bhaVar.i().get(0))) {
                    break;
                }
            } else {
                for (bni bniVar4 : list10) {
                    if (ash.d(bniVar4, bniVar4.l())) {
                    }
                }
                z = false;
            }
        }
        z = true;
        Iterator it5 = list.iterator();
        int i9 = Alert.DURATION_SHOW_INDEFINITELY;
        while (it5.hasNext()) {
            bha bhaVar2 = (bha) it5.next();
            i9 = i(i9, bhaVar2.a(), bhaVar2.d(), z5);
        }
        String str5 = "SurfaceConfig does not map to any use case";
        char c = '!';
        if (!this.t || z) {
            str = str5;
            map3 = map12;
            map4 = map13;
            arrayList2 = arrayList;
            list4 = null;
        } else {
            Iterator it6 = arrayList.iterator();
            loop9: while (it6.hasNext()) {
                str = str5;
                arrayList2 = arrayList;
                Pair pairJ = j(asiVar, list, (List) it6.next(), list10, list3, i9, map12, map13);
                HashMap map14 = map12;
                map4 = map13;
                List listB = b(asiVar, (List) pairJ.first);
                if (listB != null) {
                    int i10 = 0;
                    while (i10 < listB.size()) {
                        long jA = ((bmv) listB.get(i10)).a();
                        Integer numValueOf2 = Integer.valueOf(i10);
                        if (map14.containsKey(numValueOf2)) {
                            bha bhaVar3 = (bha) map14.get(numValueOf2);
                            map3 = map14;
                            if (!ash.c(bhaVar3.i().size() == 1 ? (bnk) bhaVar3.i().get(0) : bnk.STREAM_SHARING, jA, bhaVar3.i())) {
                                listB = null;
                                break;
                            }
                            i10++;
                            map14 = map3;
                        } else {
                            map3 = map14;
                            if (!map4.containsKey(numValueOf2)) {
                                throw new AssertionError(str);
                            }
                            bni bniVar5 = (bni) map4.get(numValueOf2);
                            if (!ash.c(bniVar5.l(), jA, bniVar5.l() == bnk.STREAM_SHARING ? (List) blz.b((bvm) bniVar5, bvm.a) : Collections.EMPTY_LIST)) {
                                listB = null;
                                break;
                            }
                            i10++;
                            map14 = map3;
                        }
                    }
                    map3 = map14;
                    if (listB == null) {
                        auy auyVar = this.n;
                        if (Build.VERSION.SDK_INT >= 33 && (jArr = (long[]) auyVar.c(CameraCharacteristics.SCALER_AVAILABLE_STREAM_USE_CASES)) != null && (jArr.length) != 0) {
                            HashSet hashSet2 = new HashSet();
                            for (long j : jArr) {
                                hashSet2.add(Long.valueOf(j));
                            }
                            Iterator it7 = listB.iterator();
                            while (it7.hasNext()) {
                                if (!hashSet2.contains(Long.valueOf(((bmv) it7.next()).a()))) {
                                    break;
                                }
                            }
                            list4 = listB;
                            break loop9;
                        }
                    }
                    map3.clear();
                    map4.clear();
                    map13 = map4;
                    str5 = str;
                    arrayList = arrayList2;
                    map12 = map3;
                    c = '!';
                    list10 = list2;
                } else {
                    map3 = map14;
                    if (listB == null) {
                    }
                    map3.clear();
                    map4.clear();
                    map13 = map4;
                    str5 = str;
                    arrayList = arrayList2;
                    map12 = map3;
                    c = '!';
                    list10 = list2;
                }
            }
            str = str5;
            map3 = map12;
            map4 = map13;
            arrayList2 = arrayList;
            list4 = null;
        }
        Range range5 = alhVar2.g;
        Iterator it8 = arrayList2.iterator();
        int i11 = Alert.DURATION_SHOW_INDEFINITELY;
        int i12 = Alert.DURATION_SHOW_INDEFINITELY;
        boolean z6 = false;
        boolean z7 = false;
        List list15 = null;
        List list16 = null;
        while (true) {
            if (!it8.hasNext()) {
                map5 = map4;
                str2 = str;
                z2 = z5;
                map6 = map3;
                list5 = list2;
                range = range5;
                i = i11;
                str3 = str4;
                list6 = list15;
                list7 = list16;
                break;
            }
            List list17 = (List) it8.next();
            map5 = map4;
            str2 = str;
            z2 = z5;
            map6 = map3;
            list5 = list2;
            range = range5;
            i = i11;
            str3 = str4;
            int i13 = i12;
            Pair pairJ2 = j(asiVar, list, list17, list5, list3, i9, null, null);
            List list18 = (List) pairJ2.first;
            int iIntValue = ((Integer) pairJ2.second).intValue();
            boolean z8 = range == null || i9 <= iIntValue || iIntValue >= ((Integer) range.getLower()).intValue();
            if (z6 || !c(asiVar, list18)) {
                list9 = list17;
            } else {
                list9 = list17;
                if (i == Integer.MAX_VALUE || i < iIntValue) {
                    i = iIntValue;
                    list15 = list9;
                }
                if (z8) {
                    if (z7) {
                        i = iIntValue;
                        i12 = i13;
                        list7 = list16;
                        list6 = list9;
                        break;
                    }
                    i = iIntValue;
                    list15 = list9;
                    z6 = true;
                    z7 = false;
                }
            }
            if (list4 == null || z7 || b(asiVar, list18) == null) {
                range5 = range;
                i12 = i13;
                i11 = i;
                str4 = str3;
                z5 = z2;
                str = str2;
                map4 = map5;
                map3 = map6;
            } else {
                if (i13 == Integer.MAX_VALUE || i13 < iIntValue) {
                    i13 = iIntValue;
                    list16 = list9;
                }
                if (z8) {
                    i12 = iIntValue;
                    if (z6) {
                        list6 = list15;
                        list7 = list9;
                        break;
                    }
                    range5 = range;
                    i11 = i;
                    str4 = str3;
                    z5 = z2;
                    str = str2;
                    map4 = map5;
                    map3 = map6;
                    list16 = list9;
                    z7 = true;
                } else {
                    range5 = range;
                    i12 = i13;
                    i11 = i;
                    str4 = str3;
                    z5 = z2;
                    str = str2;
                    map4 = map5;
                    map3 = map6;
                }
            }
        }
        if (list6 == null) {
            throw new IllegalArgumentException(str3 + this.l + " and Hardware level: " + this.p + ". May be the specified resolution is too large and not supported. Existing surfaces: " + list + " New configs: " + list5);
        }
        if (range != null) {
            if (z2) {
                arp arpVar = this.y;
                int size9 = list6.size();
                if (size9 <= 0 || size9 >= 3 || fcva.ab(list6).size() != 1) {
                    rangeArr = null;
                } else {
                    List listA = arpVar.a((Size) list6.get(0));
                    if (true == listA.isEmpty()) {
                        listA = null;
                    }
                    if (listA != null) {
                        if (list6.size() == 2) {
                            ArrayList arrayList12 = new ArrayList();
                            Iterator it9 = listA.iterator();
                            while (it9.hasNext()) {
                                Object next = it9.next();
                                Range range6 = (Range) next;
                                Iterator it10 = it9;
                                if (fdbq.f(range6.getLower(), range6.getUpper())) {
                                    arrayList12.add(next);
                                }
                                it9 = it10;
                            }
                            listA = arrayList12;
                        }
                        rangeArr = (Range[]) listA.toArray(new Range[0]);
                    }
                }
            } else {
                rangeArr = (Range[]) this.n.c(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
            }
            Range range7 = bms.h;
            if (range.equals(range7) || rangeArr == null) {
                list8 = list4;
                range2 = range7;
            } else {
                Range range8 = new Range(Integer.valueOf(Math.min(((Integer) range.getLower()).intValue(), i)), Integer.valueOf(Math.min(((Integer) range.getUpper()).intValue(), i)));
                Range range9 = range7;
                list8 = list4;
                int iH2 = 0;
                int i14 = 0;
                while (true) {
                    if (i14 >= rangeArr.length) {
                        range2 = range9;
                        break;
                    }
                    range2 = rangeArr[i14];
                    Range[] rangeArr2 = rangeArr;
                    if (i >= ((Integer) range2.getLower()).intValue()) {
                        Range range10 = true == range9.equals(range7) ? range2 : range9;
                        if (range2.equals(range8)) {
                            break;
                        }
                        try {
                            iH = h(range2.intersect(range8));
                        } catch (IllegalArgumentException unused) {
                            i3 = iH2;
                            range3 = range10;
                        }
                        if (iH2 == 0) {
                            iH2 = iH;
                            range9 = range2;
                        } else if (iH >= iH2) {
                            range3 = range10;
                            double dH = h(range10.intersect(range8));
                            try {
                                i3 = iH2;
                                try {
                                    double dH2 = h(range2.intersect(range8));
                                    double dH3 = dH2 / h(range2);
                                    double dH4 = dH / h(range3);
                                    range9 = (dH2 <= dH ? dH2 != dH ? dH4 >= 0.5d || dH3 <= dH4 : dH3 <= dH4 && (dH3 != dH4 || ((Integer) range2.getLower()).intValue() <= ((Integer) range3.getLower()).intValue()) : dH3 < 0.5d && dH3 < dH4) ? range3 : range2;
                                } catch (IllegalArgumentException unused2) {
                                    range9 = range3;
                                    if (i3 == 0 || (g(range2, range8) >= g(range9, range8) && (g(range2, range8) != g(range9, range8) || (((Integer) range2.getLower()).intValue() <= ((Integer) range9.getUpper()).intValue() && h(range2) >= h(range9))))) {
                                        iH2 = i3;
                                        i14++;
                                        rangeArr = rangeArr2;
                                    } else {
                                        iH2 = i3;
                                        range9 = range2;
                                        i14++;
                                        rangeArr = rangeArr2;
                                    }
                                }
                                try {
                                    iH2 = h(range8.intersect(range9));
                                } catch (IllegalArgumentException unused3) {
                                    if (i3 == 0) {
                                    }
                                    iH2 = i3;
                                    i14++;
                                    rangeArr = rangeArr2;
                                }
                            } catch (IllegalArgumentException unused4) {
                                i3 = iH2;
                            }
                        } else {
                            range9 = range10;
                        }
                    }
                    i14++;
                    rangeArr = rangeArr2;
                }
            }
        } else {
            list8 = list4;
            range2 = null;
        }
        Iterator it11 = list5.iterator();
        while (it11.hasNext()) {
            bni bniVar6 = (bni) it11.next();
            ?? I = bms.i((Size) list6.get(list3.indexOf(Integer.valueOf(list5.indexOf(bniVar6)))));
            I.e(alhVar2.e ? 1 : 0);
            azv azvVar = (azv) map2.get(bniVar6);
            lcg.i(azvVar);
            Iterator it12 = it11;
            bhn bhnVar = (bhn) I;
            bhnVar.a = azvVar;
            bli bliVarA = bli.a();
            bjo bjoVar2 = ale.b;
            if (bniVar6.t(bjoVar2)) {
                bliVarA.c(bjoVar2, (Long) bniVar6.m(bjoVar2));
            }
            bjo bjoVar3 = bni.w;
            if (bniVar6.t(bjoVar3)) {
                bliVarA.c(bjoVar3, (Boolean) bniVar6.m(bjoVar3));
            }
            bjo bjoVar4 = bkp.a;
            if (bniVar6.t(bjoVar4)) {
                bliVarA.c(bjoVar4, (Integer) bniVar6.m(bjoVar4));
            }
            bjo bjoVar5 = bni.D;
            if (bniVar6.t(bjoVar5)) {
                bliVarA.c(bjoVar5, (Integer) bniVar6.m(bjoVar5));
            }
            bhnVar.b = new ale(bliVarA);
            I.f(alhVar2.a);
            if (range2 != null) {
                I.b(range2);
            }
            map11.put(bniVar6, I.a());
            it11 = it12;
        }
        if (list8 != null && i == i12 && list6.size() == list7.size()) {
            int i15 = 0;
            while (true) {
                if (i15 >= list6.size()) {
                    auy auyVar2 = this.n;
                    if (Build.VERSION.SDK_INT < 33) {
                        i2 = 0;
                        while (i2 < list8.size()) {
                            List list19 = list8;
                            long jA2 = ((bmv) list19.get(i2)).a();
                            Integer numValueOf3 = Integer.valueOf(i2);
                            HashMap map15 = map6;
                            if (map15.containsKey(numValueOf3)) {
                                bha bhaVar4 = (bha) map15.get(numValueOf3);
                                bjq bjqVarA = ash.a(bhaVar4.f(), jA2);
                                if (bjqVarA != null) {
                                    map10.put(bhaVar4, bhaVar4.g(bjqVarA));
                                }
                                map7 = map5;
                            } else {
                                map7 = map5;
                                if (!map7.containsKey(numValueOf3)) {
                                    throw new AssertionError(str2);
                                }
                                bni bniVar7 = (bni) map7.get(numValueOf3);
                                bms bmsVar = (bms) map11.get(bniVar7);
                                bjq bjqVarA2 = ash.a(bmsVar.f(), jA2);
                                if (bjqVarA2 != null) {
                                    bmr bmrVarG = bmsVar.g();
                                    ((bhn) bmrVarG).b = bjqVarA2;
                                    map11.put(bniVar7, bmrVarG.a());
                                }
                            }
                            i2++;
                            list8 = list19;
                            map6 = map15;
                            map5 = map7;
                        }
                    } else {
                        ArrayList<bni> arrayList13 = new ArrayList(map11.keySet());
                        Iterator it13 = list.iterator();
                        while (it13.hasNext()) {
                            lcg.i(((bha) it13.next()).f());
                        }
                        int size10 = arrayList13.size();
                        for (int i16 = 0; i16 < size10; i16++) {
                            bms bmsVar2 = (bms) map11.get((bni) arrayList13.get(i16));
                            lcg.i(bmsVar2);
                            lcg.i(bmsVar2.f());
                        }
                        long[] jArr2 = (long[]) auyVar2.c(CameraCharacteristics.SCALER_AVAILABLE_STREAM_USE_CASES);
                        if (jArr2 != null && (jArr2.length) != 0) {
                            HashSet hashSet3 = new HashSet();
                            for (long j2 : jArr2) {
                                hashSet3.add(Long.valueOf(j2));
                            }
                            HashSet hashSet4 = new HashSet();
                            Iterator it14 = list.iterator();
                            if (it14.hasNext()) {
                                bha bhaVar5 = (bha) it14.next();
                                ?? F = bhaVar5.f();
                                bjo bjoVar6 = ale.b;
                                if (blz.g(F, bjoVar6) && ((Long) blz.b(bhaVar5.f(), bjoVar6)).longValue() != 0) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                    z4 = true;
                                    for (bni bniVar8 : arrayList13) {
                                        bjo bjoVar7 = ale.b;
                                        if (bniVar8.t(bjoVar7)) {
                                            Long l = (Long) bniVar8.m(bjoVar7);
                                            if (l.longValue() != 0) {
                                                if (z4) {
                                                    ash.b();
                                                }
                                                hashSet4.add(l);
                                                z3 = true;
                                            } else if (z3) {
                                                ash.b();
                                            }
                                        } else if (z3) {
                                            ash.b();
                                        }
                                        z4 = true;
                                    }
                                    if (z4) {
                                        Iterator it15 = hashSet4.iterator();
                                        while (it15.hasNext()) {
                                            if (!hashSet3.contains((Long) it15.next())) {
                                                i2 = 0;
                                                while (i2 < list8.size()) {
                                                }
                                            }
                                        }
                                        Iterator it16 = list.iterator();
                                        while (it16.hasNext()) {
                                            bha bhaVar6 = (bha) it16.next();
                                            ?? F2 = bhaVar6.f();
                                            bjq bjqVarA3 = ash.a(F2, ((Long) blz.b(F2, ale.b)).longValue());
                                            if (bjqVarA3 != null) {
                                                map10.put(bhaVar6, bhaVar6.g(bjqVarA3));
                                            }
                                        }
                                        int size11 = arrayList13.size();
                                        for (int i17 = 0; i17 < size11; i17++) {
                                            bni bniVar9 = (bni) arrayList13.get(i17);
                                            bms bmsVar3 = (bms) map11.get(bniVar9);
                                            ?? F3 = bmsVar3.f();
                                            bjq bjqVarA4 = ash.a(F3, ((Long) blz.b(F3, ale.b)).longValue());
                                            if (bjqVarA4 != null) {
                                                bmr bmrVarG2 = bmsVar3.g();
                                                ((bhn) bmrVarG2).b = bjqVarA4;
                                                map11.put(bniVar9, bmrVarG2.a());
                                            }
                                        }
                                    }
                                }
                            } else {
                                z3 = false;
                            }
                            z4 = false;
                            while (r5.hasNext()) {
                            }
                            if (z4) {
                            }
                        }
                    }
                } else {
                    if (!((Size) list6.get(i15)).equals(list7.get(i15))) {
                        break;
                    }
                    i15++;
                }
            }
        }
        return new Pair(map11, map10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0028, code lost:
    
        r2 = new android.util.Size(r7.videoFrameWidth, r7.videoFrameHeight);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void l() throws NumberFormatException {
        Size size;
        Size size2;
        Size[] outputSizes;
        Size sizeB = this.v.b();
        int i = 0;
        Size size3 = null;
        try {
            int i2 = Integer.parseInt(this.l);
            int[] iArr = {1, 13, 10, 8, 12, 6, 5, 4};
            int i3 = 0;
            while (true) {
                if (i3 >= 8) {
                    size = null;
                    break;
                }
                int i4 = iArr[i3];
                ali aliVar = this.m;
                if (aliVar.b(i2, i4) && (r7 = aliVar.a(i2, i4)) != null) {
                    break;
                } else {
                    i3++;
                }
            }
        } catch (NumberFormatException unused) {
        }
        if (size != null) {
            size2 = size;
        } else {
            try {
                outputSizes = this.n.b().a().getOutputSizes(MediaRecorder.class);
            } catch (Throwable unused2) {
                outputSizes = null;
            }
            if (outputSizes != null) {
                Arrays.sort(outputSizes, new bnv(true));
                while (true) {
                    if (i >= outputSizes.length) {
                        break;
                    }
                    Size size4 = outputSizes[i];
                    int width = size4.getWidth();
                    Size size5 = bsd.f;
                    if (width <= size5.getWidth() && size4.getHeight() <= size5.getHeight()) {
                        size3 = size4;
                        break;
                    }
                    i++;
                }
            }
            if (size3 == null) {
                size = bsd.d;
                size2 = size;
            } else {
                size2 = size3;
            }
        }
        this.a = new bhq(bsd.c, new HashMap(), sizeB, new HashMap(), size2, new HashMap(), new HashMap());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void m(Map map, Size size, int i) {
        if (this.s) {
            Size sizeN = n(this.n.b().a(), i, false);
            Integer numValueOf = Integer.valueOf(i);
            if (sizeN != null) {
                size = (Size) Collections.min(Arrays.asList(size, sizeN), new bnv());
            }
            map.put(numValueOf, size);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final Size n(StreamConfigurationMap streamConfigurationMap, int i, boolean z) {
        Size[] outputSizes;
        Size[] highResolutionOutputSizes;
        try {
            outputSizes = i == 34 ? streamConfigurationMap.getOutputSizes(SurfaceTexture.class) : streamConfigurationMap.getOutputSizes(i);
        } catch (Throwable unused) {
            outputSizes = null;
        }
        if (outputSizes == null || outputSizes.length == 0) {
            return null;
        }
        bnv bnvVar = new bnv();
        Size size = (Size) Collections.max(Arrays.asList(outputSizes), bnvVar);
        Size size2 = bsd.a;
        if (z && (highResolutionOutputSizes = streamConfigurationMap.getHighResolutionOutputSizes(i)) != null && highResolutionOutputSizes.length > 0) {
            size2 = (Size) Collections.max(Arrays.asList(highResolutionOutputSizes), bnvVar);
        }
        return (Size) Collections.max(Arrays.asList(size, size2), bnvVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final Range o(Range range, Range range2) {
        if (range2 == null) {
            return range;
        }
        if (range != null) {
            try {
                return range2.intersect(range);
            } catch (IllegalArgumentException unused) {
            }
        }
        return range2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final bmw a(int i) {
        StreamConfigurationMap streamConfigurationMap;
        List list = this.b;
        Integer numValueOf = Integer.valueOf(i);
        if (!list.contains(numValueOf)) {
            m(((bhq) this.a).b, bsd.e, i);
            m(((bhq) this.a).d, bsd.g, i);
            Map map = ((bhq) this.a).f;
            auy auyVar = this.n;
            Size sizeN = n(auyVar.b().a(), i, true);
            if (sizeN != null) {
                map.put(numValueOf, sizeN);
            }
            Map map2 = ((bhq) this.a).g;
            if (Build.VERSION.SDK_INT >= 31 && this.u && (streamConfigurationMap = (StreamConfigurationMap) auyVar.c(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP_MAXIMUM_RESOLUTION)) != null) {
                map2.put(numValueOf, n(streamConfigurationMap, i, true));
            }
            this.b.add(numValueOf);
        }
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final List b(asi asiVar, List list) {
        bjo bjoVar = ash.a;
        if (((alh) asiVar).b != 8) {
            return null;
        }
        Iterator it = this.k.iterator();
        while (it.hasNext()) {
            List listA = ((bmt) it.next()).a(list);
            if (listA != null) {
                return listA;
            }
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final boolean c(asi asiVar, List list) {
        List list2;
        Map map = this.h;
        if (map.containsKey(asiVar)) {
            list2 = (List) map.get(asiVar);
        } else {
            ArrayList arrayList = new ArrayList();
            alh alhVar = (alh) asiVar;
            if (alhVar.d) {
                List list3 = this.j;
                if (list3.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList();
                    bmt bmtVar = new bmt();
                    bmu bmuVar = bmu.MAXIMUM;
                    bmu[] bmuVarArr = bmv.b;
                    bmtVar.b(new bhp(4, bmuVar, 0L));
                    arrayList2.add(bmtVar);
                    bmt bmtVar2 = new bmt();
                    bmtVar2.b(new bhp(1, bmu.PREVIEW, 0L));
                    bmtVar2.b(new bhp(4, bmuVar, 0L));
                    arrayList2.add(bmtVar2);
                    list3.addAll(arrayList2);
                }
                arrayList.addAll(list3);
            } else if (alhVar.e) {
                List list4 = this.g;
                if (list4.isEmpty()) {
                    arp arpVar = this.y;
                    if (arpVar.c()) {
                        list4.clear();
                        Size size = (Size) arpVar.b.a();
                        if (size != null) {
                            bmw bmwVarA = a(34);
                            ArrayList arrayList3 = new ArrayList();
                            bmv bmvVarE = bmv.e(34, size, bmwVarA, 2);
                            bmt bmtVar3 = new bmt();
                            bmtVar3.b(bmvVarE);
                            arrayList3.add(bmtVar3);
                            bmt bmtVar4 = new bmt();
                            bmtVar4.b(bmvVarE);
                            bmtVar4.b(bmvVarE);
                            arrayList3.add(bmtVar4);
                            list4.addAll(arrayList3);
                        }
                    }
                }
                arrayList.addAll(list4);
            } else {
                int i = alhVar.b;
                if (i == 8) {
                    arrayList.addAll(alhVar.c ? this.f : this.c);
                } else if (i == 10) {
                    arrayList.addAll(this.i);
                }
            }
            map.put(asiVar, arrayList);
            list2 = arrayList;
        }
        Iterator it = list2.iterator();
        boolean z = false;
        while (it.hasNext()) {
            z = ((bmt) it.next()).a(list) != null;
            if (z) {
                break;
            }
        }
        return z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r11v1, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r11v2, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r11v3, resolved type: boolean */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0261  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Pair d(List list, Map map, boolean z, boolean z2) {
        boolean z3;
        Range range;
        Map map2;
        boolean z4;
        Range range2;
        int i;
        int i2;
        int i3;
        azv azvVarA;
        boolean z5;
        Map map3;
        azv azvVarA2;
        azv azvVarA3;
        int i4;
        aqs aqsVar = this.v;
        aqsVar.a = aqsVar.a();
        if (this.a == null) {
            l();
        } else {
            Size sizeB = aqsVar.b();
            bhq bhqVar = (bhq) this.a;
            this.a = new bhq(bhqVar.a, bhqVar.b, sizeB, bhqVar.d, bhqVar.e, bhqVar.f, bhqVar.g);
        }
        Set setKeySet = map.keySet();
        setKeySet.getClass();
        ArrayList arrayList = new ArrayList(fcva.p(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((bha) it.next()).c());
        }
        ArrayList arrayList2 = new ArrayList(fcva.p(setKeySet, 10));
        Iterator it2 = setKeySet.iterator();
        while (it2.hasNext()) {
            Range rangeF = ((bni) it2.next()).f(bms.h);
            rangeF.getClass();
            arrayList2.add(rangeF);
        }
        List listAh = fcva.ah(arrayList, arrayList2);
        if (listAh.isEmpty()) {
            range = bms.h;
            range.getClass();
        } else {
            Object objN = fcva.N(listAh);
            objN.getClass();
            Range range3 = (Range) objN;
            if (listAh.isEmpty()) {
                z3 = true;
                lcg.b(z3, new fdae() { // from class: aro
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        return "targetHighSpeedFrameRate should be the same.";
                    }
                });
                range = range3;
            } else {
                Iterator it3 = listAh.iterator();
                while (it3.hasNext()) {
                    if (!fdbq.f((Range) it3.next(), range3)) {
                        z3 = false;
                        break;
                    }
                }
                z3 = true;
                lcg.b(z3, new fdae() { // from class: aro
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        return "targetHighSpeedFrameRate should be the same.";
                    }
                });
                range = range3;
            }
        }
        boolean zEquals = range.equals(bms.h);
        boolean z6 = !zEquals;
        if (zEquals) {
            map2 = map;
        } else {
            arp arpVar = this.y;
            List listD = arp.d(fcva.ao(map.values()));
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : listD) {
                if (arpVar.b().contains((Size) obj)) {
                    arrayList3.add(obj);
                }
            }
            Map linkedHashMap = new LinkedHashMap(fcwa.a(map.size()));
            for (Map.Entry entry : map.entrySet()) {
                Object key = entry.getKey();
                List list2 = (List) entry.getValue();
                ArrayList arrayList4 = new ArrayList();
                for (Object obj2 : list2) {
                    if (arrayList3.contains((Size) obj2)) {
                        arrayList4.add(obj2);
                    }
                }
                linkedHashMap.put(key, arrayList4);
            }
            map2 = linkedHashMap;
        }
        List arrayList5 = new ArrayList(map2.keySet());
        int i5 = 0;
        List arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        Iterator it4 = arrayList5.iterator();
        while (it4.hasNext()) {
            Integer numValueOf = Integer.valueOf(((bni) it4.next()).y());
            if (!arrayList7.contains(numValueOf)) {
                arrayList7.add(numValueOf);
            }
        }
        Collections.sort(arrayList7);
        Collections.reverse(arrayList7);
        int size = arrayList7.size();
        int i6 = 0;
        while (i6 < size) {
            int iIntValue = ((Integer) arrayList7.get(i6)).intValue();
            Iterator it5 = arrayList5.iterator();
            while (true) {
                i4 = i6 + 1;
                if (it5.hasNext()) {
                    bni bniVar = (bni) it5.next();
                    int i7 = i5;
                    if (iIntValue == bniVar.y()) {
                        arrayList6.add(Integer.valueOf(arrayList5.indexOf(bniVar)));
                    }
                    i5 = i7;
                }
            }
            i6 = i4;
        }
        int i8 = i5;
        aqt aqtVar = this.x;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it6 = list.iterator();
        while (it6.hasNext()) {
            linkedHashSet.add(((bha) it6.next()).e());
        }
        awa awaVar = aqtVar.b;
        Set setC = awaVar.c();
        HashSet hashSet = new HashSet(setC);
        Iterator it7 = linkedHashSet.iterator();
        while (it7.hasNext()) {
            aqt.b(hashSet, (azv) it7.next(), awaVar);
        }
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        ArrayList arrayList10 = new ArrayList();
        Iterator it8 = arrayList6.iterator();
        while (it8.hasNext()) {
            bni bniVar2 = (bni) arrayList5.get(((Integer) it8.next()).intValue());
            Range range4 = range;
            azv azvVarG = bniVar2.g();
            boolean z7 = zEquals;
            if (j$.util.Objects.equals(azvVarG, azv.a)) {
                arrayList10.add(bniVar2);
                range = range4;
                zEquals = z7;
            } else {
                int i9 = azvVarG.h;
                List list3 = arrayList6;
                if (i9 == 2) {
                    arrayList9.add(bniVar2);
                    range = range4;
                    zEquals = z7;
                    arrayList6 = list3;
                } else if (i9 == 0) {
                    if (azvVarG.i == 0) {
                        arrayList8.add(bniVar2);
                    }
                    range = range4;
                    zEquals = z7;
                    arrayList6 = list3;
                } else {
                    if (azvVarG.i != 0) {
                        if (i9 == 0) {
                        }
                        arrayList8.add(bniVar2);
                        range = range4;
                        zEquals = z7;
                        arrayList6 = list3;
                    }
                    arrayList9.add(bniVar2);
                    range = range4;
                    zEquals = z7;
                    arrayList6 = list3;
                }
            }
        }
        Range range5 = range;
        boolean z8 = zEquals;
        List list4 = arrayList6;
        Map map4 = new HashMap();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        ArrayList arrayList11 = new ArrayList();
        arrayList11.addAll(arrayList8);
        arrayList11.addAll(arrayList9);
        arrayList11.addAll(arrayList10);
        int size2 = arrayList11.size();
        int i10 = i8;
        while (i10 < size2) {
            bni bniVar3 = (bni) arrayList11.get(i10);
            azv azvVarG2 = bniVar3.g();
            String strP = bniVar3.p();
            ArrayList arrayList12 = arrayList11;
            if (!azvVarG2.b()) {
                int i11 = azvVarG2.h;
                i2 = size2;
                int i12 = azvVarG2.i;
                i3 = i10;
                if (i11 != 1) {
                    azvVarA = aqt.a(azvVarG2, linkedHashSet, hashSet);
                    if (azvVarA == null) {
                        z5 = z6;
                        Object[] objArr = new Object[3];
                        objArr[i8] = strP;
                        objArr[1] = azvVarG2;
                        objArr[2] = azvVarA;
                        bbs.a("DynamicRangeResolver", String.format("Resolved dynamic range for use case %s from existing attached surface.\n%s\n->\n%s", objArr));
                        azvVarA2 = azvVarA;
                        map3 = map2;
                    } else {
                        z5 = z6;
                        azv azvVarA4 = aqt.a(azvVarG2, linkedHashSet2, hashSet);
                        if (azvVarA4 != null) {
                            Object[] objArr2 = new Object[3];
                            objArr2[i8] = strP;
                            objArr2[1] = azvVarG2;
                            objArr2[2] = azvVarA4;
                            bbs.a("DynamicRangeResolver", String.format("Resolved dynamic range for use case %s from concurrently bound use case.\n%s\n->\n%s", objArr2));
                            map3 = map2;
                            azvVarA2 = azvVarA4;
                        } else {
                            azv azvVar = azv.b;
                            if (aqt.d(azvVarG2, azvVar, hashSet)) {
                                map3 = map2;
                                Object[] objArr3 = new Object[3];
                                objArr3[i8] = strP;
                                objArr3[1] = azvVarG2;
                                objArr3[2] = azvVar;
                                bbs.a("DynamicRangeResolver", String.format("Resolved dynamic range for use case %s to no compatible HDR dynamic ranges.\n%s\n->\n%s", objArr3));
                                azvVarA2 = azvVar;
                            } else {
                                map3 = map2;
                                if (i11 == 2 && (i12 == 10 || i12 == 0)) {
                                    LinkedHashSet linkedHashSet3 = new LinkedHashSet();
                                    if (Build.VERSION.SDK_INT >= 33) {
                                        Long l = (Long) aqtVar.a.c(CameraCharacteristics.REQUEST_RECOMMENDED_TEN_BIT_DYNAMIC_RANGE_PROFILE);
                                        azvVarA3 = l != null ? avy.a(l.longValue()) : null;
                                        if (azvVarA3 != null) {
                                            linkedHashSet3.add(azvVarA3);
                                        }
                                    } else {
                                        azvVarA3 = null;
                                    }
                                    linkedHashSet3.add(azv.c);
                                    azvVarA2 = aqt.a(azvVarG2, linkedHashSet3, hashSet);
                                    if (azvVarA2 != null) {
                                        String str = true != j$.util.Objects.equals(azvVarA2, azvVarA3) ? "required" : "recommended";
                                        Object[] objArr4 = new Object[4];
                                        objArr4[i8] = strP;
                                        objArr4[1] = str;
                                        objArr4[2] = azvVarG2;
                                        objArr4[3] = azvVarA2;
                                        bbs.a("DynamicRangeResolver", String.format("Resolved dynamic range for use case %s from %s 10-bit supported dynamic range.\n%s\n->\n%s", objArr4));
                                    }
                                } else {
                                    Iterator it9 = hashSet.iterator();
                                    while (it9.hasNext()) {
                                        azv azvVar2 = (azv) it9.next();
                                        Iterator it10 = it9;
                                        lcg.d(azvVar2.b(), "Candidate dynamic range must be fully specified.");
                                        if (!azvVar2.equals(azvVar) && aqt.c(azvVarG2, azvVar2)) {
                                            Object[] objArr5 = new Object[3];
                                            objArr5[i8] = strP;
                                            objArr5[1] = azvVarG2;
                                            objArr5[2] = azvVar2;
                                            bbs.a("DynamicRangeResolver", String.format("Resolved dynamic range for use case %s from validated dynamic range constraints or supported HDR dynamic ranges.\n%s\n->\n%s", objArr5));
                                            azvVarA2 = azvVar2;
                                            break;
                                        }
                                        it9 = it10;
                                    }
                                    azvVarA2 = null;
                                }
                            }
                        }
                    }
                } else if (i12 == 0) {
                    azvVarA2 = azv.b;
                    z5 = z6;
                    map3 = map2;
                    if (!hashSet.contains(azvVarA2)) {
                        azvVarA2 = null;
                    }
                } else {
                    i11 = 1;
                    azvVarA = aqt.a(azvVarG2, linkedHashSet, hashSet);
                    if (azvVarA == null) {
                    }
                }
            } else if (hashSet.contains(azvVarG2)) {
                i2 = size2;
                i3 = i10;
                z5 = z6;
                azvVarA2 = azvVarG2;
                map3 = map2;
            } else {
                i2 = size2;
                i3 = i10;
                z5 = z6;
                map3 = map2;
                azvVarA2 = null;
            }
            if (azvVarA2 == null) {
                String strP2 = bniVar3.p();
                String strJoin = TextUtils.join("\n  ", setC);
                String strJoin2 = TextUtils.join("\n  ", hashSet);
                Object[] objArr6 = new Object[4];
                objArr6[i8] = strP2;
                objArr6[1] = azvVarG2;
                objArr6[2] = strJoin;
                objArr6[3] = strJoin2;
                throw new IllegalArgumentException(String.format("Unable to resolve supported dynamic range. The dynamic range may not be supported on the device or may not be allowed concurrently with other attached use cases.\nUse case:\n  %s\nRequested dynamic range:\n  %s\nSupported dynamic ranges:\n  %s\nConstrained set of concurrent dynamic ranges:\n  %s", objArr6));
            }
            aqt.b(hashSet, azvVarA2, awaVar);
            map4.put(bniVar3, azvVarA2);
            if (!linkedHashSet.contains(azvVarA2)) {
                linkedHashSet2.add(azvVarA2);
            }
            i10 = i3 + 1;
            arrayList11 = arrayList12;
            size2 = i2;
            map2 = map3;
            z6 = z5;
        }
        boolean z9 = z6;
        Map map5 = map2;
        Iterator it11 = list.iterator();
        while (true) {
            if (it11.hasNext()) {
                if (((bha) it11.next()).a() == 4101) {
                    break;
                }
            } else {
                Iterator it12 = map5.keySet().iterator();
                while (it12.hasNext()) {
                    if (((bni) it12.next()).a() == 4101) {
                    }
                }
                z4 = i8;
            }
        }
        z4 = 1;
        if (z8) {
            Iterator it13 = list.iterator();
            Range rangeO = null;
            while (it13.hasNext()) {
                rangeO = o(((bha) it13.next()).b(), rangeO);
            }
            Iterator it14 = list4.iterator();
            while (it14.hasNext()) {
                rangeO = o(((bni) arrayList5.get(((Integer) it14.next()).intValue())).e(null), rangeO);
            }
            range2 = rangeO;
        } else {
            range2 = range5;
        }
        Iterator it15 = map4.values().iterator();
        while (true) {
            if (!it15.hasNext()) {
                i = 8;
                break;
            }
            i = 10;
            if (((azv) it15.next()).i == 10) {
                break;
            }
        }
        int i13 = i;
        if (!z8 && !this.y.c()) {
            throw new IllegalArgumentException("High-speed session is not supported on this device.");
        }
        asi alhVar = new alh(z2, i13, z, z4, z9, false, range2);
        map4.values();
        "WITHOUT_FEATURE_COMBO".toString();
        bbs.a("SupportedSurfaceCombination", "resolveSpecsByCheckingMethod: checkingMethod = ".concat("WITHOUT_FEATURE_COMBO"));
        return k(alhVar, list, map5, arrayList5, list4, map4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final bmv e(int i, Size size) {
        return bmv.e(i, size, a(i), 2);
    }
}
