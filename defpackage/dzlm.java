package defpackage;

import android.content.Context;
import android.text.TextUtils;
import androidx.car.app.model.Alert;
import com.android.vcard.VCardConfig;
import com.google.common.util.concurrent.ListenableFuture;
import j$.util.Collection;
import j$.util.stream.Stream;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dzlm {
    public final dzlj a;
    public final fcsu b;
    public final dzvy c;
    public final fcsu d;
    public final eygg e;
    private final dzfu f;
    private final Executor g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dzlm(dzlj dzljVar, fcsu fcsuVar, dzfu dzfuVar, dzvz dzvzVar, final fcsu fcsuVar2, Executor executor, eygg eyggVar, fcsu fcsuVar3) {
        this.a = dzljVar;
        this.f = dzfuVar;
        this.b = fcsuVar;
        this.g = executor;
        this.d = new fcsu() { // from class: dzlk
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fcsu
            public final Object b() {
                fcsu fcsuVar4 = fcsuVar2;
                if (!((ejwi) fcsuVar4.b()).g()) {
                    return null;
                }
                return null;
            }
        };
        Context context = (Context) dzvzVar.a.b();
        context.getClass();
        Executor executor2 = (Executor) dzvzVar.b.b();
        executor2.getClass();
        dzwc dzwcVar = (dzwc) dzvzVar.c.b();
        dzwcVar.getClass();
        Boolean bool = (Boolean) dzvzVar.d.b();
        bool.getClass();
        boolean zBooleanValue = bool.booleanValue();
        ejwi ejwiVar = (ejwi) ((eyig) dzvzVar.e).a;
        dzvu dzvuVar = (dzvu) dzvzVar.f.b();
        dzvuVar.getClass();
        this.c = new dzvy(context, executor2, dzwcVar, eyggVar, zBooleanValue, ejwiVar, fcsuVar3, dzvuVar);
        this.e = eyggVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long a(String str) {
        if (!this.f.a) {
            dzvy dzvyVar = this.c;
            if (dzvyVar.c.b()) {
                return -1L;
            }
            boolean z = dzvyVar.b;
            dzwd dzwdVar = dzvyVar.a;
            if (z) {
                return dzwdVar.a(str);
            }
        }
        return -1L;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ListenableFuture b(final dzlf dzlfVar) {
        return this.f.a ? eork.g() : eork.n(new eooy() { // from class: dzll
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX DEBUG: Multi-variable search result rejected for r0v19, resolved type: MessageType */
            /* JADX DEBUG: Multi-variable search result rejected for r4v16, resolved type: MessageType */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:103:0x02df A[LOOP:1: B:101:0x02dc->B:103:0x02df, LOOP_END] */
            @Override // defpackage.eooy
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final ListenableFuture a() throws NoSuchAlgorithmException {
                fehf fehfVarC;
                String strC;
                RuntimeException runtimeException;
                int i;
                int i2;
                int i3;
                long j;
                ArrayList arrayList;
                RuntimeException runtimeException2;
                boolean z;
                int i4;
                dzii dziiVar;
                int i5;
                dzic[] dzicVarArr;
                dzkx dzkxVar = (dzkx) dzlfVar;
                boolean z2 = dzkxVar.g;
                dzlm dzlmVar = this.a;
                char c = 2;
                if (z2) {
                    fehc fehcVar = (fehc) fehf.a.createBuilder();
                    fehcVar.copyOnWrite();
                    fehf fehfVar = (fehf) fehcVar.instance;
                    fehfVar.d = 2;
                    fehfVar.b |= 4;
                    fehfVarC = fehcVar.build();
                } else {
                    Long l = dzkxVar.f;
                    dzvy dzvyVar = dzlmVar.c;
                    boolean z3 = dzvyVar.b;
                    dzwd dzwdVar = dzvyVar.a;
                    fehfVarC = z3 ? dzwdVar.c(l) : dzwdVar.e();
                }
                if (fehfVarC.c == -1) {
                    return eorv.a;
                }
                dzls dzlsVar = (dzls) dzlmVar.b.b();
                feix feixVar = dzkxVar.c;
                feiw feiwVar = (feiw) feixVar.toBuilder();
                fehj fehjVar = (fehj) fehl.a.createBuilder();
                int i6 = dzlsVar.n;
                fehjVar.copyOnWrite();
                fehl fehlVar = (fehl) fehjVar.instance;
                fehlVar.e = i6 - 1;
                fehlVar.b |= 4;
                String str = dzlsVar.b;
                boolean z4 = true;
                if (str != null) {
                    fehjVar.copyOnWrite();
                    fehl fehlVar2 = (fehl) fehjVar.instance;
                    fehlVar2.b |= 1;
                    fehlVar2.c = str;
                }
                fehjVar.copyOnWrite();
                fehl fehlVar3 = (fehl) fehjVar.instance;
                fehlVar3.b |= 8;
                fehlVar3.f = 757365213L;
                String str2 = dzlsVar.d;
                if (str2 != null) {
                    fehjVar.copyOnWrite();
                    fehl fehlVar4 = (fehl) fehjVar.instance;
                    fehlVar4.b |= 2;
                    fehlVar4.d = str2;
                }
                feep feepVar = feixVar.f;
                if (feepVar == null) {
                    feepVar = feep.a;
                }
                fehb fehbVar = feepVar.d;
                if (fehbVar == null) {
                    fehbVar = fehb.a;
                }
                fegz fegzVar = fehbVar.c;
                if (fegzVar == null) {
                    fegzVar = fegz.a;
                }
                if ((fegzVar.b & 8) == 0 || !((Boolean) dzlsVar.h.b()).booleanValue()) {
                    strC = dzlsVar.c;
                } else {
                    feep feepVar2 = feixVar.f;
                    if (feepVar2 == null) {
                        feepVar2 = feep.a;
                    }
                    fehb fehbVar2 = feepVar2.d;
                    if (fehbVar2 == null) {
                        fehbVar2 = fehb.a;
                    }
                    fegz fegzVar2 = fehbVar2.c;
                    if (fegzVar2 == null) {
                        fegzVar2 = fegz.a;
                    }
                    strC = dzjr.c(str, fegzVar2.f);
                }
                if (strC != null) {
                    fehjVar.copyOnWrite();
                    fehl fehlVar5 = (fehl) fehjVar.instance;
                    fehlVar5.b |= 16;
                    fehlVar5.g = strC;
                }
                dzlc dzlcVar = dzlsVar.i;
                if (((feixVar.b & 64) != 0 && ((Boolean) dzlcVar.b.b()).booleanValue()) || (((feixVar.b & 131072) != 0 && ((Boolean) dzlcVar.c.b()).booleanValue()) || ((Boolean) dzlcVar.d.b()).booleanValue())) {
                    ejwi ejwiVar = (ejwi) dzlcVar.a.a.get();
                    if (ejwiVar.g()) {
                        String str3 = (String) ejwiVar.c();
                        if (str3.equals("com.android.vending")) {
                            fehjVar.copyOnWrite();
                            fehl fehlVar6 = (fehl) fehjVar.instance;
                            fehlVar6.b |= 64;
                            fehlVar6.h = true;
                        } else {
                            fehjVar.copyOnWrite();
                            fehl fehlVar7 = (fehl) fehjVar.instance;
                            fehlVar7.b |= 128;
                            fehlVar7.i = str3;
                        }
                    }
                }
                feiwVar.copyOnWrite();
                feix feixVar2 = (feix) feiwVar.instance;
                fehl fehlVar8 = (fehl) fehjVar.build();
                fehlVar8.getClass();
                feixVar2.x = fehlVar8;
                feixVar2.b |= VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
                if (dqyw.h(dzlsVar.a)) {
                    feib feibVar = (feib) feic.a.createBuilder();
                    long freeSpace = dzlsVar.e.a().getFreeSpace() / 1024;
                    feibVar.copyOnWrite();
                    feic feicVar = (feic) feibVar.instance;
                    feicVar.b |= 1;
                    feicVar.c = freeSpace;
                    long jLongValue = ((Long) dzlsVar.f.get()).longValue();
                    feibVar.copyOnWrite();
                    feic feicVar2 = (feic) feibVar.instance;
                    feicVar2.b |= 2;
                    feicVar2.d = jLongValue;
                    feiwVar.copyOnWrite();
                    feix feixVar3 = (feix) feiwVar.instance;
                    feic feicVar3 = (feic) feibVar.build();
                    feicVar3.getClass();
                    feixVar3.z = feicVar3;
                    feixVar3.b |= VCardConfig.FLAG_REFRAIN_PHONE_NUMBER_FORMATTING;
                }
                ejxr ejxrVar = dzlsVar.g;
                RuntimeException runtimeException3 = null;
                boolean zIsEmpty = TextUtils.isEmpty(null);
                int i7 = VCardConfig.FLAG_CONVERT_PHONETIC_NAME_STRINGS;
                if (!zIsEmpty) {
                    fehi fehiVar = feixVar.B;
                    if (fehiVar == null) {
                        fehiVar = fehi.a;
                    }
                    fehh fehhVar = (fehh) fehiVar.toBuilder();
                    if (((fehi) fehhVar.instance).c.isEmpty()) {
                        fehhVar.copyOnWrite();
                        throw null;
                    }
                    String str4 = ((String) null) + "::" + ((fehi) fehhVar.instance).c;
                    fehhVar.copyOnWrite();
                    fehi fehiVar2 = (fehi) fehhVar.instance;
                    fehiVar2.b |= 1;
                    fehiVar2.c = str4;
                    feiwVar.copyOnWrite();
                    feix feixVar4 = (feix) feiwVar.instance;
                    fehi fehiVar3 = (fehi) fehhVar.build();
                    fehiVar3.getClass();
                    feixVar4.B = fehiVar3;
                    feixVar4.b |= VCardConfig.FLAG_CONVERT_PHONETIC_NAME_STRINGS;
                }
                dzii dziiVar2 = dzkxVar.l;
                int i8 = 0;
                if (dziiVar2 != null) {
                    ejwi ejwiVar2 = dzlsVar.j;
                    int i9 = dzkxVar.m;
                    ArrayList arrayList2 = new ArrayList();
                    int i10 = 0;
                    while (true) {
                        dzil[] dzilVarArr = dziiVar2.b;
                        char c2 = c;
                        if (i10 >= dzilVarArr.length) {
                            break;
                        }
                        dzil dzilVar = dzilVarArr[i10];
                        int i11 = dziiVar2.c[i10];
                        if (i9 <= 0) {
                            dzicVarArr = new dzic[i8];
                            dziiVar = dziiVar2;
                            runtimeException2 = runtimeException3;
                            z = z4;
                        } else {
                            runtimeException2 = runtimeException3;
                            int iMax = Math.max(i11 - Math.min(i9, 19), i8);
                            z = z4;
                            int i12 = i11 - iMax;
                            if (i12 <= 0) {
                                dzicVarArr = new dzic[i8];
                                dziiVar = dziiVar2;
                            } else {
                                i4 = i7;
                                dzic[] dzicVarArr2 = new dzic[i12];
                                while (i8 < i12) {
                                    dzicVarArr2[i8] = (dzic) dzilVar.a.get((i8 + iMax) % 20);
                                    i8++;
                                    dziiVar2 = dziiVar2;
                                }
                                dziiVar = dziiVar2;
                                int i13 = dzilVar.c;
                                if (i13 >= i11) {
                                    i5 = i13 - i11;
                                } else {
                                    int i14 = dzilVar.d;
                                    i5 = (i13 - 27) + (Alert.DURATION_SHOW_INDEFINITELY - i11);
                                }
                                int i15 = (i5 - (20 - i12)) + 1;
                                if (i15 >= i12) {
                                    dzicVarArr = new dzic[0];
                                } else if (i15 > 0) {
                                    int i16 = i12 - i15;
                                    dzic[] dzicVarArr3 = new dzic[i16];
                                    System.arraycopy(dzicVarArr2, i15, dzicVarArr3, 0, i16);
                                    dzicVarArr = dzicVarArr3;
                                } else {
                                    dzicVarArr = dzicVarArr2;
                                }
                                for (dzic dzicVar : dzicVarArr) {
                                    arrayList2.add(new dzig(dzicVar, i10));
                                }
                                i10++;
                                c = c2;
                                runtimeException3 = runtimeException2;
                                z4 = z;
                                i7 = i4;
                                dziiVar2 = dziiVar;
                                i8 = 0;
                            }
                        }
                        i4 = i7;
                        while (i < dzicVarArr.length) {
                        }
                        i10++;
                        c = c2;
                        runtimeException3 = runtimeException2;
                        z4 = z;
                        i7 = i4;
                        dziiVar2 = dziiVar;
                        i8 = 0;
                    }
                    runtimeException = runtimeException3;
                    i = i7;
                    Collections.sort(arrayList2, new Comparator() { // from class: dzif
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.Comparator
                        public final int compare(Object obj, Object obj2) {
                            return Long.compare(((dzig) obj).a.a, ((dzig) obj2).a.a);
                        }
                    });
                    fehz fehzVar = (fehz) feia.a.createBuilder();
                    ArrayList arrayList3 = new ArrayList();
                    int iMax2 = Math.max(arrayList2.size() - i9, 0);
                    long j2 = 0;
                    while (iMax2 < arrayList2.size()) {
                        dzig dzigVar = (dzig) arrayList2.get(iMax2);
                        dzic dzicVar2 = dzigVar.a;
                        dzib dzibVar = dzicVar2.g;
                        if (dzibVar != null) {
                            feih feihVar = (feih) feii.a.createBuilder();
                            dzhz dzhzVar = (dzhz) dzibVar;
                            int iIntValue = dzhzVar.a.intValue();
                            feihVar.copyOnWrite();
                            feii feiiVar = (feii) feihVar.instance;
                            i3 = iMax2;
                            feiiVar.b |= 1;
                            feiiVar.c = iIntValue;
                            j = j2;
                            evvp evvpVarD = evxc.d(dzicVar2.a);
                            feihVar.copyOnWrite();
                            feii feiiVar2 = (feii) feihVar.instance;
                            evvpVarD.getClass();
                            feiiVar2.d = evvpVarD;
                            feiiVar2.b |= 2;
                            int i17 = dzicVar2.d;
                            feihVar.copyOnWrite();
                            feii feiiVar3 = (feii) feihVar.instance;
                            feiiVar3.b |= 16;
                            feiiVar3.g = i17;
                            feihVar.copyOnWrite();
                            feii feiiVar4 = (feii) feihVar.instance;
                            feiiVar4.b |= 32;
                            feiiVar4.h = dzhzVar.d;
                            feihVar.copyOnWrite();
                            feii feiiVar5 = (feii) feihVar.instance;
                            feiiVar5.b |= 4;
                            feiiVar5.e = dzhzVar.b;
                            feihVar.copyOnWrite();
                            feii feiiVar6 = (feii) feihVar.instance;
                            feiiVar6.b |= 8;
                            feiiVar6.f = dzhzVar.c;
                            arrayList3.add((feii) feihVar.build());
                        } else {
                            i3 = iMax2;
                            j = j2;
                            int i18 = dzigVar.b;
                            Long lA = erxf.a(dzicVar2.b + "." + dzicVar2.c + ":" + dzicVar2.d);
                            if (lA != null) {
                                long jLongValue2 = lA.longValue();
                                fehzVar.copyOnWrite();
                                feia feiaVar = (feia) fehzVar.instance;
                                evta evtaVar = feiaVar.b;
                                if (!evtaVar.c()) {
                                    feiaVar.b = evsn.mutableCopy(evtaVar);
                                }
                                feiaVar.b.g(jLongValue2);
                                int size = ((feia) fehzVar.instance).b.size() - 1;
                                j2 = dzicVar2.a / 1000000;
                                long j3 = j2 - j;
                                fehzVar.copyOnWrite();
                                feia feiaVar2 = (feia) fehzVar.instance;
                                arrayList = arrayList3;
                                evta evtaVar2 = feiaVar2.c;
                                if (!evtaVar2.c()) {
                                    feiaVar2.c = evsn.mutableCopy(evtaVar2);
                                }
                                feiaVar2.c.g(j3);
                                fehzVar.copyOnWrite();
                                feia feiaVar3 = (feia) fehzVar.instance;
                                evsx evsxVar = feiaVar3.d;
                                if (!evsxVar.c()) {
                                    feiaVar3.d = evsn.mutableCopy(evsxVar);
                                }
                                feiaVar3.d.h(i18);
                                int i19 = 0;
                                while (true) {
                                    int[] iArr = dzicVar2.e;
                                    if (i19 < iArr.length) {
                                        int i20 = iArr[i19];
                                        fehzVar.copyOnWrite();
                                        feia feiaVar4 = (feia) fehzVar.instance;
                                        evsx evsxVar2 = feiaVar4.e;
                                        if (!evsxVar2.c()) {
                                            feiaVar4.e = evsn.mutableCopy(evsxVar2);
                                        }
                                        feiaVar4.e.h(size);
                                        fehzVar.copyOnWrite();
                                        feia feiaVar5 = (feia) fehzVar.instance;
                                        evsx evsxVar3 = feiaVar5.f;
                                        if (!evsxVar3.c()) {
                                            feiaVar5.f = evsn.mutableCopy(evsxVar3);
                                        }
                                        feiaVar5.f.h(i20);
                                        String str5 = dzicVar2.f[i19];
                                        fehzVar.copyOnWrite();
                                        feia feiaVar6 = (feia) fehzVar.instance;
                                        str5.getClass();
                                        evtg evtgVar = feiaVar6.g;
                                        if (!evtgVar.c()) {
                                            feiaVar6.g = evsn.mutableCopy(evtgVar);
                                        }
                                        feiaVar6.g.add(str5);
                                        i19++;
                                    }
                                }
                            }
                            iMax2 = i3 + 1;
                            arrayList3 = arrayList;
                        }
                        j2 = j;
                        arrayList = arrayList3;
                        iMax2 = i3 + 1;
                        arrayList3 = arrayList;
                    }
                    dzia dziaVar = new dzia((feia) fehzVar.build(), ekgb.n(arrayList3));
                    feia feiaVar7 = dziaVar.a;
                    feiwVar.copyOnWrite();
                    feix feixVar5 = (feix) feiwVar.instance;
                    feixVar5.v = feiaVar7;
                    feixVar5.b |= 4194304;
                    ekgb ekgbVar = dziaVar.b;
                    feiwVar.copyOnWrite();
                    feix feixVar6 = (feix) feiwVar.instance;
                    evtg evtgVar2 = feixVar6.w;
                    if (!evtgVar2.c()) {
                        feixVar6.w = evsn.mutableCopy(evtgVar2);
                    }
                    evpz.addAll(ekgbVar, feixVar6.w);
                } else {
                    runtimeException = null;
                    i = 134217728;
                }
                ejwi ejwiVar3 = dzlsVar.k;
                if (dzkxVar.i && (i2 = dzkxVar.j) > 0) {
                    if (((Boolean) dzlsVar.m.b()).booleanValue()) {
                        Stream map = Collection.EL.stream(((eimd) ((ejwt) ejwiVar3).a).a.a()).filter(dzkxVar.k).map(new eimc());
                        int i21 = ekgb.d;
                        ekgb ekgbVar2 = (ekgb) map.collect(ekcv.a);
                        if (!ekgbVar2.isEmpty()) {
                            feiwVar.a(ekjz.g(dzls.a(ekgbVar2, i2), new ejvr() { // from class: dzlq
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ejvr
                                public final Object apply(Object obj) {
                                    fejw fejwVar = (fejw) obj;
                                    fejh fejhVar = (fejh) feji.a.createBuilder();
                                    fejhVar.copyOnWrite();
                                    feji fejiVar = (feji) fejhVar.instance;
                                    fejwVar.getClass();
                                    fejiVar.d = fejwVar;
                                    fejiVar.c = 3;
                                    fejd fejdVar = (fejd) fejg.a.createBuilder();
                                    fejdVar.copyOnWrite();
                                    fejg.a((fejg) fejdVar.instance);
                                    fejg fejgVar = (fejg) fejdVar.build();
                                    fejhVar.copyOnWrite();
                                    feji fejiVar2 = (feji) fejhVar.instance;
                                    fejgVar.getClass();
                                    fejiVar2.e = fejgVar;
                                    fejiVar2.b |= 1;
                                    return (feji) fejhVar.build();
                                }
                            }));
                        }
                    } else {
                        Stream map2 = Collection.EL.stream(((eimd) ((ejwt) ejwiVar3).a).a.a()).filter(dzkxVar.k).map(new eimb());
                        int i22 = ekgb.d;
                        ekgb ekgbVar3 = (ekgb) map2.collect(ekcv.a);
                        if (!ekgbVar3.isEmpty()) {
                            feiwVar.a(ekjz.g(dzls.a(ekgbVar3, i2), new ejvr() { // from class: dzlr
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ejvr
                                public final Object apply(Object obj) {
                                    fegm fegmVar = (fegm) obj;
                                    fejh fejhVar = (fejh) feji.a.createBuilder();
                                    fejhVar.copyOnWrite();
                                    feji fejiVar = (feji) fejhVar.instance;
                                    fegmVar.getClass();
                                    fejiVar.d = fegmVar;
                                    fejiVar.c = 1;
                                    fejd fejdVar = (fejd) fejg.a.createBuilder();
                                    fejdVar.copyOnWrite();
                                    fejg.a((fejg) fejdVar.instance);
                                    fejg fejgVar = (fejg) fejdVar.build();
                                    fejhVar.copyOnWrite();
                                    feji fejiVar2 = (feji) fejhVar.instance;
                                    fejgVar.getClass();
                                    fejiVar2.e = fejgVar;
                                    fejiVar2.b = 1 | fejiVar2.b;
                                    return (feji) fejhVar.build();
                                }
                            }));
                        }
                    }
                }
                if (dzkxVar.h != null) {
                    throw runtimeException;
                }
                ejwi ejwiVar4 = dzlsVar.l;
                feiw feiwVar2 = (feiw) ((feix) feiwVar.build()).toBuilder();
                feiwVar2.copyOnWrite();
                feix feixVar7 = (feix) feiwVar2.instance;
                fehfVarC.getClass();
                feixVar7.t = fehfVarC;
                feixVar7.b |= 2097152;
                String str6 = dzkxVar.a;
                if (dzkxVar.b) {
                    if (str6 != null) {
                        feiwVar2.copyOnWrite();
                        feix feixVar8 = (feix) feiwVar2.instance;
                        feixVar8.b |= 4;
                        feixVar8.e = str6;
                    } else {
                        feiwVar2.copyOnWrite();
                        feix feixVar9 = (feix) feiwVar2.instance;
                        feixVar9.b &= -5;
                        feixVar9.e = feix.a.e;
                    }
                } else if (str6 != null) {
                    feiwVar2.copyOnWrite();
                    feix feixVar10 = (feix) feiwVar2.instance;
                    feixVar10.b |= 2;
                    feixVar10.d = str6;
                } else {
                    feiwVar2.copyOnWrite();
                    feix feixVar11 = (feix) feiwVar2.instance;
                    feixVar11.b &= -3;
                    feixVar11.d = feix.a.d;
                }
                dzlmVar.d.b();
                feef feefVar = (feef) feeg.a.createBuilder();
                feeg feegVar = dzkxVar.d;
                fcsu fcsuVarB = ((dzjv) dzlmVar.e.b()).b();
                if (feegVar != null) {
                    feefVar.mergeFrom((feef) feegVar);
                } else if (fcsuVarB != null) {
                    try {
                        feefVar.mergeFrom((feef) fcsuVarB.b());
                    } catch (RuntimeException e) {
                        ((ekrd) ((ekrd) ((ekrd) dzfq.a.j()).g(e)).h("com/google/android/libraries/performance/primes/metrics/core/MetricRecorder", "recordMetric", (char) 182, "MetricRecorder.java")).q("Failed to get metric extension from configuration object");
                    }
                }
                if (!((feeg) feefVar.build()).equals(feeg.a)) {
                    feiwVar2.copyOnWrite();
                    feix feixVar12 = (feix) feiwVar2.instance;
                    feeg feegVar2 = (feeg) feefVar.build();
                    feegVar2.getClass();
                    feixVar12.A = feegVar2;
                    feixVar12.b |= VCardConfig.FLAG_APPEND_TYPE_PARAM;
                }
                String str7 = dzkxVar.e;
                if (str7 != null) {
                    fehh fehhVar2 = (fehh) fehi.a.createBuilder();
                    fehhVar2.copyOnWrite();
                    fehi fehiVar4 = (fehi) fehhVar2.instance;
                    fehiVar4.b |= 1;
                    fehiVar4.c = str7;
                    feiwVar2.copyOnWrite();
                    feix feixVar13 = (feix) feiwVar2.instance;
                    fehi fehiVar5 = (fehi) fehhVar2.build();
                    fehiVar5.getClass();
                    feixVar13.B = fehiVar5;
                    feixVar13.b |= i;
                }
                dzlj dzljVar = dzlmVar.a;
                feix feixVar14 = (feix) feiwVar2.build();
                ekgb ekgbVar4 = (ekgb) dzljVar.a.get();
                ekfw ekfwVarD = ekgb.d(ekgbVar4.size());
                int size2 = ekgbVar4.size();
                RuntimeException runtimeException4 = runtimeException;
                for (int i23 = 0; i23 < size2; i23++) {
                    try {
                        ekfwVarD.h(((dzwn) ekgbVar4.get(i23)).b(feixVar14));
                    } catch (RuntimeException e2) {
                        ((ekrd) ((ekrd) ((ekrd) dzfq.a.j()).g(e2)).h("com/google/android/libraries/performance/primes/metrics/core/MetricDispatcher", "dispatch", '<', "MetricDispatcher.java")).q("One transmitter failed to send message");
                        if (runtimeException4 == null) {
                            runtimeException4 = e2;
                        } else {
                            runtimeException4.addSuppressed(e2);
                        }
                    }
                }
                if (runtimeException4 != null) {
                    throw runtimeException4;
                }
                ListenableFuture listenableFutureA = eork.c(ekfwVarD.g()).a(new Callable() { // from class: dzlh
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return null;
                    }
                }, eoqg.a);
                dzlmVar.c.c.a();
                return listenableFutureA;
            }
        }, this.g);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean c(String str) {
        return a(str) != -1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean d() {
        dzvy dzvyVar = this.c;
        return dzvyVar.b && dzvyVar.a.d();
    }
}
