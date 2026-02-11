package defpackage;

import j$.util.DesugarCollections;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import java.security.spec.ECPoint;
import java.util.Iterator;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dhqq implements dhqw {
    public final ekrg a;
    public final dhqd b;
    private final dhxa c;
    private final dhob d;
    private final fdjq e;
    private final dhpy f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dhqq(dhxa dhxaVar, dhob dhobVar, dhqd dhqdVar, dhpy dhpyVar, fdjq fdjqVar) {
        dhxaVar.getClass();
        dhobVar.getClass();
        this.c = dhxaVar;
        this.d = dhobVar;
        this.b = dhqdVar;
        this.f = dhpyVar;
        this.e = fdjqVar;
        this.a = ekrg.c("com/google/android/libraries/abuse/hades/moirai/download/PersephoneGrpcBlobFetcher");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0588  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x05c9  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x05d2  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0632  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0665  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x06db  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0435 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:187:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:188:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:189:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0404  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    @Override // defpackage.dhqw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(dhnv dhnvVar, fdap fdapVar, Map map, boolean z, boolean z2, boolean z3, fcxy fcxyVar) throws Throwable {
        dhqn dhqnVar;
        dhwz dhwzVarA;
        int i;
        fdap fdapVar2;
        boolean z4;
        dhnv dhnvVar2;
        int i2;
        boolean z5;
        Map map2;
        boolean z6;
        fdap fdapVar3;
        dhwz dhwzVar;
        fdap fdapVar4;
        eqso eqsoVar;
        fcyl fcylVar;
        boolean z7;
        dhoa dhoaVar;
        Object obj;
        boolean z8;
        etpz etpzVar;
        boolean z9;
        boolean z10;
        dhoa dhoaVar2;
        dhwz dhwzVar2;
        etqg etqgVarA;
        eldz eldzVar;
        elcv elcvVarF;
        String str;
        Charset charset;
        byte[] bytes;
        etpu etpuVar;
        boolean z11;
        dhwz dhwzVar3;
        etqq etqqVar;
        etpz etpzVar2;
        etpz etpzVar3;
        boolean z12;
        dhoa dhoaVar3;
        dhoa dhoaVar4;
        etpz etpzVar4;
        etpz etpzVar5;
        etqq etqqVar2;
        evqs evqsVar;
        boolean z13;
        etqc etqcVar;
        byte[] bArr;
        etqc etqcVar2;
        if (fcxyVar instanceof dhqn) {
            dhqnVar = (dhqn) fcxyVar;
            int i3 = dhqnVar.k;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                dhqnVar.k = i3 - Integer.MIN_VALUE;
            } else {
                dhqnVar = new dhqn(this, fcxyVar);
            }
        }
        Object objF = dhqnVar.i;
        fcyl fcylVar2 = fcyl.a;
        switch (dhqnVar.k) {
            case 0:
                fctl.b(objF);
                dhxa dhxaVar = this.c;
                dhwzVarA = dhxaVar.a(dhnvVar);
                if (fdbq.f(dhnvVar.b, "")) {
                    String str2 = (String) map.get("client_role");
                    if (str2 == null) {
                        str2 = "default";
                    }
                    if (fdbq.f(str2, "default")) {
                        i = 0;
                    }
                    dhwz dhwzVarA2 = dhxaVar.a(dhnvVar);
                    dhqnVar.a = dhnvVar;
                    fdapVar2 = fdapVar;
                    dhqnVar.b = fdapVar2;
                    dhqnVar.c = map;
                    dhqnVar.d = dhwzVarA;
                    dhqnVar.e = z;
                    z4 = z2;
                    dhqnVar.f = z4;
                    dhqnVar.g = z3;
                    dhqnVar.h = i;
                    dhqnVar.k = 1;
                    objF = dhwzVarA2.f(dhqnVar);
                    if (objF != fcylVar2) {
                    }
                    return fcylVar2;
                }
                i = 1;
                dhwz dhwzVarA22 = dhxaVar.a(dhnvVar);
                dhqnVar.a = dhnvVar;
                fdapVar2 = fdapVar;
                dhqnVar.b = fdapVar2;
                dhqnVar.c = map;
                dhqnVar.d = dhwzVarA;
                dhqnVar.e = z;
                z4 = z2;
                dhqnVar.f = z4;
                dhqnVar.g = z3;
                dhqnVar.h = i;
                dhqnVar.k = 1;
                objF = dhwzVarA22.f(dhqnVar);
                if (objF != fcylVar2) {
                    dhnvVar2 = dhnvVar;
                    i2 = i;
                    z5 = z;
                    map2 = map;
                    z6 = z3;
                    ((Boolean) objF).booleanValue();
                    dhob dhobVar = this.d;
                    dhqnVar.a = dhnvVar2;
                    dhqnVar.b = fdapVar2;
                    dhqnVar.c = map2;
                    dhqnVar.d = dhwzVarA;
                    dhqnVar.e = z5;
                    dhqnVar.f = z4;
                    dhqnVar.g = z6;
                    dhqnVar.h = i2;
                    dhqnVar.k = 2;
                    objF = dhobVar.a(dhqnVar);
                    if (objF != fcylVar2) {
                        fdapVar3 = fdapVar2;
                        dhwzVar = dhwzVarA;
                        Map map3 = map2;
                        fdapVar4 = fdapVar3;
                        dhoa dhoaVar5 = (dhoa) objF;
                        eldz eldzVarF = eldz.h.f();
                        dhnv dhnvVar3 = dhnvVar2;
                        eqsoVar = dhoaVar5.a;
                        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(128);
                        boolean z14 = z6;
                        if (eqsoVar.a() == 1) {
                            throw new IllegalArgumentException("Expected exactly 1 key.");
                        }
                        byteBufferAllocate.put((byte) 4);
                        eqsg eqsgVar = eqsoVar.c().a;
                        if (eqsgVar instanceof erbb) {
                            byteBufferAllocate.put(((erbb) eqsgVar).b.c());
                        } else {
                            if (!(eqsgVar instanceof eram)) {
                                throw new IllegalArgumentException("Unexpected key type: ".concat(String.valueOf(String.valueOf(eqsgVar.getClass()))));
                            }
                            ECPoint eCPoint = ((eram) eqsgVar).b;
                            if (eCPoint == null) {
                                throw new IllegalArgumentException("Invalid eciesPublicKey. ECPoint is null.");
                            }
                            dbcc.a(byteBufferAllocate, eCPoint.getAffineX());
                            dbcc.a(byteBufferAllocate, eCPoint.getAffineY());
                        }
                        byteBufferAllocate.flip();
                        int i4 = elcz.a;
                        String strJ = eldzVarF.j(elcx.a.a(byteBufferAllocate).e());
                        ekrg ekrgVar = this.a;
                        ((ekrd) ekrgVar.h().h("com/google/android/libraries/abuse/hades/moirai/download/PersephoneGrpcBlobFetcher", "fetch", 80, "PersephoneGrpcBlobFetcher.kt")).t("PersephoneGrpcBlobFetcher downloading with public key hash %s.", strJ);
                        int i5 = 1 != i2 ? 3 : 4;
                        ((ekrd) ekrgVar.h().h("com/google/android/libraries/abuse/hades/moirai/download/PersephoneGrpcBlobFetcher", "fetch", 90, "PersephoneGrpcBlobFetcher.kt")).t("Using %s protections", "non-PKVM");
                        try {
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            erml ermlVar = eqsoVar.a;
                            eqso.j(ermlVar);
                            try {
                                ermlVar.writeTo(byteArrayOutputStream);
                                byteArrayOutputStream.close();
                                evqs evqsVarX = evqs.x(byteArrayOutputStream.toByteArray());
                                dhqnVar.a = fdapVar4;
                                dhqnVar.b = dhwzVar;
                                dhqnVar.c = dhoaVar5;
                                dhqnVar.d = null;
                                dhqnVar.e = z5;
                                dhqnVar.f = z4;
                                dhqnVar.g = z14;
                                dhqnVar.k = 3;
                                Map mapJ = fcwa.j(fcwa.c(new fcti("language_code", "en")), map3);
                                etqp etqpVar = (etqp) etqq.a.createBuilder();
                                etqpVar.getClass();
                                int i6 = i5;
                                etpp etppVar = (etpp) etpq.a.createBuilder();
                                etppVar.getClass();
                                String strA = dhnvVar3.a();
                                etppVar.copyOnWrite();
                                ((etpq) etppVar.instance).e = strA;
                                etpr etprVar = (etpr) etps.a.createBuilder();
                                etprVar.getClass();
                                etprVar.copyOnWrite();
                                ((etps) etprVar.instance).b = i6 - 2;
                                etprVar.copyOnWrite();
                                boolean z15 = z5;
                                ((etps) etprVar.instance).c = 757365213L;
                                evsn evsnVarBuild = etprVar.build();
                                evsnVarBuild.getClass();
                                etppVar.copyOnWrite();
                                etpq etpqVar = (etpq) etppVar.instance;
                                etpqVar.f = (etps) evsnVarBuild;
                                etpqVar.b |= 1;
                                String str3 = (String) map3.get("device_tier");
                                if (str3 == null) {
                                    str3 = "Ultra";
                                }
                                etppVar.copyOnWrite();
                                ((etpq) etppVar.instance).c = str3;
                                fdep fdepVar = new fdep(new fdeq(fcwa.q(mapJ), true, new fdap() { // from class: dhqr
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.fdap
                                    public final Object invoke(Object obj2) {
                                        ((Map.Entry) obj2).getClass();
                                        return Boolean.valueOf(!fdbq.f((String) r2.getKey(), "device_tier"));
                                    }
                                }));
                                while (fdepVar.hasNext()) {
                                    Map.Entry entry = (Map.Entry) fdepVar.next();
                                    String str4 = (String) entry.getKey();
                                    String str5 = (String) entry.getValue();
                                    DesugarCollections.unmodifiableList(((etpq) etppVar.instance).d).getClass();
                                    etqi etqiVar = (etqi) etqj.a.createBuilder();
                                    etqiVar.getClass();
                                    etqk.b(str4, etqiVar);
                                    etqk.c(str5, etqiVar);
                                    etqj etqjVarA = etqk.a(etqiVar);
                                    etppVar.copyOnWrite();
                                    etpq etpqVar2 = (etpq) etppVar.instance;
                                    evtg evtgVar = etpqVar2.d;
                                    if (!evtgVar.c()) {
                                        etpqVar2.d = evsn.mutableCopy(evtgVar);
                                    }
                                    etpqVar2.d.add(etqjVarA);
                                }
                                evsn evsnVarBuild2 = etppVar.build();
                                evsnVarBuild2.getClass();
                                etqpVar.copyOnWrite();
                                etqq etqqVar3 = (etqq) etqpVar.instance;
                                etqqVar3.c = (etpq) evsnVarBuild2;
                                etqqVar3.b |= 1;
                                etpt etptVar = (etpt) etpu.a.createBuilder();
                                etptVar.getClass();
                                etptVar.copyOnWrite();
                                ((etpu) etptVar.instance).d = 0L;
                                etptVar.copyOnWrite();
                                ((etpu) etptVar.instance).c = 0L;
                                evvp evvpVar = evvp.a;
                                evvpVar.getClass();
                                etptVar.copyOnWrite();
                                etpu etpuVar2 = (etpu) etptVar.instance;
                                etpuVar2.e = evvpVar;
                                etpuVar2.b |= 1;
                                evsn evsnVarBuild3 = etptVar.build();
                                evsnVarBuild3.getClass();
                                etqpVar.copyOnWrite();
                                etqq etqqVar4 = (etqq) etqpVar.instance;
                                etqqVar4.d = (etpu) evsnVarBuild3;
                                etqqVar4.b |= 2;
                                etpv etpvVar = (etpv) etpw.a.createBuilder();
                                etpvVar.getClass();
                                etpvVar.copyOnWrite();
                                ((etpw) etpvVar.instance).b = evqsVarX;
                                evsn evsnVarBuild4 = etpvVar.build();
                                evsnVarBuild4.getClass();
                                etqpVar.copyOnWrite();
                                etqq etqqVar5 = (etqq) etqpVar.instance;
                                etqqVar5.e = (etpw) evsnVarBuild4;
                                etqqVar5.b |= 4;
                                evsn evsnVarBuild5 = etqpVar.build();
                                evsnVarBuild5.getClass();
                                etqq etqqVar6 = (etqq) evsnVarBuild5;
                                fcylVar = fcylVar2;
                                if (etqqVar6 == fcylVar) {
                                    return fcylVar;
                                }
                                z7 = z15;
                                dhoaVar = dhoaVar5;
                                obj = etqqVar6;
                                z8 = z14;
                                etqq etqqVar7 = (etqq) obj;
                                etpx etpxVar = (etpx) etpy.a.createBuilder();
                                etpxVar.getClass();
                                etpzVar = new etpz(etpxVar);
                                dhqnVar.a = dhwzVar;
                                dhqnVar.b = dhoaVar;
                                dhqnVar.c = etqqVar7;
                                dhqnVar.d = etpzVar;
                                dhqnVar.l = etpzVar;
                                dhqnVar.m = etpzVar;
                                dhqnVar.e = z7;
                                dhqnVar.f = z4;
                                dhqnVar.g = z8;
                                dhqnVar.k = 4;
                                if (fdapVar4 != null) {
                                    ((ekrd) this.a.h().h("com/google/android/libraries/abuse/hades/moirai/download/PersephoneGrpcBlobFetcher", "getIntegrityCheck", 148, "PersephoneGrpcBlobFetcher.kt")).q("Integrity check is not setup");
                                    etqf etqfVar = (etqf) etqg.a.createBuilder();
                                    etqfVar.getClass();
                                    etqh.b(4, etqfVar);
                                    etqgVarA = etqh.a(etqfVar);
                                    z9 = z8;
                                    z10 = z7;
                                    dhoaVar2 = dhoaVar;
                                    dhwzVar2 = dhwzVar;
                                } else {
                                    try {
                                        etqqVar7.getClass();
                                        eldzVar = eldz.e;
                                        int i7 = elcz.a;
                                        elcvVarF = ((elcj) elcx.a).f();
                                        z9 = z8;
                                    } catch (Exception e) {
                                        e = e;
                                        z9 = z8;
                                    }
                                    try {
                                        etpq etpqVar3 = etqqVar7.c;
                                        if (etpqVar3 == null) {
                                            etpqVar3 = etpq.a;
                                        }
                                        str = etpqVar3.c;
                                        str.getClass();
                                        z10 = z7;
                                    } catch (Exception e2) {
                                        e = e2;
                                        z10 = z7;
                                        dhoaVar2 = dhoaVar;
                                        dhwzVar2 = dhwzVar;
                                        ((ekrd) ((ekrd) this.a.h()).g(e).h("com/google/android/libraries/abuse/hades/moirai/download/PersephoneGrpcBlobFetcher", "getIntegrityCheck", 155, "PersephoneGrpcBlobFetcher.kt")).q("Failed to get integrity check");
                                        etqf etqfVar2 = (etqf) etqg.a.createBuilder();
                                        etqfVar2.getClass();
                                        etqh.b(6, etqfVar2);
                                        etqgVarA = etqh.a(etqfVar2);
                                        objF = etqgVarA;
                                        if (objF != fcylVar) {
                                        }
                                    }
                                    try {
                                        charset = fdfy.a;
                                        bytes = str.getBytes(charset);
                                        bytes.getClass();
                                        dhoaVar2 = dhoaVar;
                                    } catch (Exception e3) {
                                        e = e3;
                                        dhoaVar2 = dhoaVar;
                                        dhwzVar2 = dhwzVar;
                                        ((ekrd) ((ekrd) this.a.h()).g(e).h("com/google/android/libraries/abuse/hades/moirai/download/PersephoneGrpcBlobFetcher", "getIntegrityCheck", 155, "PersephoneGrpcBlobFetcher.kt")).q("Failed to get integrity check");
                                        etqf etqfVar22 = (etqf) etqg.a.createBuilder();
                                        etqfVar22.getClass();
                                        etqh.b(6, etqfVar22);
                                        etqgVarA = etqh.a(etqfVar22);
                                        objF = etqgVarA;
                                        if (objF != fcylVar) {
                                        }
                                    }
                                    try {
                                        ((elci) elcvVarF).j(bytes);
                                        etpq etpqVar4 = etqqVar7.c;
                                        if (etpqVar4 == null) {
                                            etpqVar4 = etpq.a;
                                        }
                                        String str6 = etpqVar4.e;
                                        str6.getClass();
                                        byte[] bytes2 = str6.getBytes(charset);
                                        bytes2.getClass();
                                        ((elci) elcvVarF).j(bytes2);
                                        etpuVar = etqqVar7.d;
                                        if (etpuVar == null) {
                                            etpuVar = etpu.a;
                                        }
                                        dhwzVar2 = dhwzVar;
                                    } catch (Exception e4) {
                                        e = e4;
                                        dhwzVar2 = dhwzVar;
                                        ((ekrd) ((ekrd) this.a.h()).g(e).h("com/google/android/libraries/abuse/hades/moirai/download/PersephoneGrpcBlobFetcher", "getIntegrityCheck", 155, "PersephoneGrpcBlobFetcher.kt")).q("Failed to get integrity check");
                                        etqf etqfVar222 = (etqf) etqg.a.createBuilder();
                                        etqfVar222.getClass();
                                        etqh.b(6, etqfVar222);
                                        etqgVarA = etqh.a(etqfVar222);
                                        objF = etqgVarA;
                                        if (objF != fcylVar) {
                                        }
                                    }
                                    try {
                                        ((elci) elcvVarF).i(etpuVar.d);
                                        etpu etpuVar3 = etqqVar7.d;
                                        if (etpuVar3 == null) {
                                            etpuVar3 = etpu.a;
                                        }
                                        ((elci) elcvVarF).i(etpuVar3.c);
                                        etpu etpuVar4 = etqqVar7.d;
                                        if (etpuVar4 == null) {
                                            etpuVar4 = etpu.a;
                                        }
                                        evvp evvpVar2 = etpuVar4.e;
                                        if (evvpVar2 == null) {
                                            evvpVar2 = evvp.a;
                                        }
                                        ((elci) elcvVarF).i(evvpVar2.b);
                                        etpu etpuVar5 = etqqVar7.d;
                                        if (etpuVar5 == null) {
                                            etpuVar5 = etpu.a;
                                        }
                                        evvp evvpVar3 = etpuVar5.e;
                                        if (evvpVar3 == null) {
                                            evvpVar3 = evvp.a;
                                        }
                                        ((elci) elcvVarF).h(evvpVar3.c);
                                        etpq etpqVar5 = etqqVar7.c;
                                        if (etpqVar5 == null) {
                                            etpqVar5 = etpq.a;
                                        }
                                        Iterator it = etpqVar5.d.iterator();
                                        while (it.hasNext()) {
                                            etqj etqjVar = (etqj) it.next();
                                            String str7 = etqjVar.b;
                                            str7.getClass();
                                            byte[] bytes3 = str7.getBytes(charset);
                                            bytes3.getClass();
                                            Iterator it2 = it;
                                            ((elci) elcvVarF).j(bytes3);
                                            String str8 = etqjVar.c;
                                            str8.getClass();
                                            byte[] bytes4 = str8.getBytes(charset);
                                            bytes4.getClass();
                                            ((elci) elcvVarF).j(bytes4);
                                            it = it2;
                                        }
                                        evqs evqsVar2 = (evqs) fdapVar4.invoke(eldzVar.j(elcvVarF.r().e()));
                                        etqf etqfVar3 = (etqf) etqg.a.createBuilder();
                                        etqfVar3.getClass();
                                        evqsVar2.getClass();
                                        etqfVar3.copyOnWrite();
                                        ((etqg) etqfVar3.instance).b = evqsVar2;
                                        etqh.b(true != evqsVar2.H() ? 3 : 5, etqfVar3);
                                        etqgVarA = etqh.a(etqfVar3);
                                    } catch (Exception e5) {
                                        e = e5;
                                        ((ekrd) ((ekrd) this.a.h()).g(e).h("com/google/android/libraries/abuse/hades/moirai/download/PersephoneGrpcBlobFetcher", "getIntegrityCheck", 155, "PersephoneGrpcBlobFetcher.kt")).q("Failed to get integrity check");
                                        etqf etqfVar2222 = (etqf) etqg.a.createBuilder();
                                        etqfVar2222.getClass();
                                        etqh.b(6, etqfVar2222);
                                        etqgVarA = etqh.a(etqfVar2222);
                                        objF = etqgVarA;
                                        if (objF != fcylVar) {
                                        }
                                    }
                                }
                                objF = etqgVarA;
                                if (objF != fcylVar) {
                                    return fcylVar;
                                }
                                z11 = z10;
                                dhwzVar3 = dhwzVar2;
                                etqqVar = etqqVar7;
                                etpzVar2 = etpzVar;
                                etpzVar3 = etpzVar2;
                                z12 = z9;
                                dhoaVar3 = dhoaVar2;
                                etqg etqgVar = (etqg) objF;
                                etqgVar.getClass();
                                etpx etpxVar2 = etpzVar2.a;
                                etpxVar2.copyOnWrite();
                                etpy etpyVar = (etpy) etpxVar2.instance;
                                etpy etpyVar2 = etpy.a;
                                etpyVar.d = etqgVar;
                                etpyVar.b |= 2;
                                dhqnVar.a = dhoaVar3;
                                dhqnVar.b = etqqVar;
                                dhqnVar.c = etpzVar;
                                dhqnVar.d = etpzVar3;
                                dhqnVar.l = null;
                                dhqnVar.m = null;
                                dhqnVar.e = z11;
                                dhqnVar.f = z4;
                                dhqnVar.g = z12;
                                dhqnVar.k = 5;
                                objF = dhwzVar3.c(dhqnVar);
                                if (objF != fcylVar) {
                                    return fcylVar;
                                }
                                etpz etpzVar6 = etpzVar3;
                                dhoaVar4 = dhoaVar3;
                                etpzVar4 = etpzVar6;
                                etpzVar5 = etpzVar;
                                etqqVar2 = etqqVar;
                                evqsVar = (evqs) objF;
                                if (evqsVar != null) {
                                    etpx etpxVar3 = etpzVar4.a;
                                    etpxVar3.copyOnWrite();
                                    etpy etpyVar3 = (etpy) etpxVar3.instance;
                                    etpy etpyVar4 = etpy.a;
                                    etpyVar3.e = evqsVar;
                                }
                                etqqVar2.getClass();
                                etpx etpxVar4 = etpzVar4.a;
                                etpxVar4.copyOnWrite();
                                etpy etpyVar5 = (etpy) etpxVar4.instance;
                                etpy etpyVar6 = etpy.a;
                                etpyVar5.c = etqqVar2;
                                etpyVar5.b |= 1;
                                etqz etqzVar = (etqz) etra.a.createBuilder();
                                etqzVar.getClass();
                                etqzVar.copyOnWrite();
                                ((etra) etqzVar.instance).c = true;
                                etqzVar.copyOnWrite();
                                ((etra) etqzVar.instance).b = true;
                                evsn evsnVarBuild6 = etqzVar.build();
                                evsnVarBuild6.getClass();
                                etpxVar4.copyOnWrite();
                                etpy etpyVar7 = (etpy) etpxVar4.instance;
                                etpyVar7.f = (etra) evsnVarBuild6;
                                etpyVar7.b |= 4;
                                int i8 = (z4 || !z12) ? 4 : 3;
                                etpxVar4.copyOnWrite();
                                ((etpy) etpxVar4.instance).g = i8 - 2;
                                evsn evsnVarBuild7 = etpzVar5.a.build();
                                evsnVarBuild7.getClass();
                                dhpy dhpyVar = this.f;
                                dhqo dhqoVar = new dhqo(this, (etpy) evsnVarBuild7, null);
                                dhqnVar.a = dhoaVar4;
                                dhqnVar.b = null;
                                dhqnVar.c = null;
                                dhqnVar.d = null;
                                dhqnVar.e = z11;
                                dhqnVar.k = 6;
                                objF = dhpyVar.a(dhqoVar, dhqnVar);
                                if (objF != fcylVar) {
                                    return fcylVar;
                                }
                                z13 = z11;
                                etqcVar = (etqc) objF;
                                ((ekrd) this.a.h().h("com/google/android/libraries/abuse/hades/moirai/download/PersephoneGrpcBlobFetcher", "fetch", 128, "PersephoneGrpcBlobFetcher.kt")).t("Flag value of enableInclusionProofCheck is %s.", Boolean.valueOf(z13));
                                if (z13 || (etqcVar.b & 8) == 0) {
                                    bArr = null;
                                } else {
                                    fdjq fdjqVar = this.e;
                                    dhqp dhqpVar = new dhqp(this, null);
                                    dhqnVar.a = dhoaVar4;
                                    dhqnVar.b = etqcVar;
                                    dhqnVar.k = 7;
                                    Object objA = fdin.a(fdjqVar, dhqpVar, dhqnVar);
                                    if (objA == fcylVar) {
                                        return fcylVar;
                                    }
                                    objF = objA;
                                    etqcVar2 = etqcVar;
                                    bArr = (byte[]) objF;
                                    etqcVar = etqcVar2;
                                }
                            } catch (Throwable th) {
                                byteArrayOutputStream.close();
                                throw th;
                            }
                        } catch (IOException unused) {
                            throw new GeneralSecurityException("Serialize keyset failed");
                        }
                    }
                }
                return fcylVar2;
                return new dhqv(etqcVar, bArr);
            case 1:
                i2 = dhqnVar.h;
                z6 = dhqnVar.g;
                boolean z16 = dhqnVar.f;
                z5 = dhqnVar.e;
                dhwz dhwzVar4 = (dhwz) dhqnVar.d;
                map2 = (Map) dhqnVar.c;
                fdap fdapVar5 = (fdap) dhqnVar.b;
                dhnvVar2 = (dhnv) dhqnVar.a;
                fctl.b(objF);
                z4 = z16;
                dhwzVarA = dhwzVar4;
                fdapVar2 = fdapVar5;
                ((Boolean) objF).booleanValue();
                dhob dhobVar2 = this.d;
                dhqnVar.a = dhnvVar2;
                dhqnVar.b = fdapVar2;
                dhqnVar.c = map2;
                dhqnVar.d = dhwzVarA;
                dhqnVar.e = z5;
                dhqnVar.f = z4;
                dhqnVar.g = z6;
                dhqnVar.h = i2;
                dhqnVar.k = 2;
                objF = dhobVar2.a(dhqnVar);
                if (objF != fcylVar2) {
                }
                return fcylVar2;
            case 2:
                i2 = dhqnVar.h;
                z6 = dhqnVar.g;
                boolean z17 = dhqnVar.f;
                z5 = dhqnVar.e;
                dhwzVar = (dhwz) dhqnVar.d;
                map2 = (Map) dhqnVar.c;
                fdap fdapVar6 = (fdap) dhqnVar.b;
                dhnvVar2 = (dhnv) dhqnVar.a;
                fctl.b(objF);
                fdapVar3 = fdapVar6;
                z4 = z17;
                Map map32 = map2;
                fdapVar4 = fdapVar3;
                dhoa dhoaVar52 = (dhoa) objF;
                eldz eldzVarF2 = eldz.h.f();
                dhnv dhnvVar32 = dhnvVar2;
                eqsoVar = dhoaVar52.a;
                ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(128);
                boolean z142 = z6;
                if (eqsoVar.a() == 1) {
                }
                break;
            case 3:
                boolean z18 = dhqnVar.g;
                boolean z19 = dhqnVar.f;
                z7 = dhqnVar.e;
                dhoaVar = (dhoa) dhqnVar.c;
                dhwzVar = (dhwz) dhqnVar.b;
                fdapVar4 = (fdap) dhqnVar.a;
                fctl.b(objF);
                z8 = z18;
                obj = objF;
                z4 = z19;
                fcylVar = fcylVar2;
                etqq etqqVar72 = (etqq) obj;
                etpx etpxVar5 = (etpx) etpy.a.createBuilder();
                etpxVar5.getClass();
                etpzVar = new etpz(etpxVar5);
                dhqnVar.a = dhwzVar;
                dhqnVar.b = dhoaVar;
                dhqnVar.c = etqqVar72;
                dhqnVar.d = etpzVar;
                dhqnVar.l = etpzVar;
                dhqnVar.m = etpzVar;
                dhqnVar.e = z7;
                dhqnVar.f = z4;
                dhqnVar.g = z8;
                dhqnVar.k = 4;
                if (fdapVar4 != null) {
                }
                objF = etqgVarA;
                if (objF != fcylVar) {
                }
                break;
            case 4:
                z12 = dhqnVar.g;
                boolean z20 = dhqnVar.f;
                z11 = dhqnVar.e;
                etpzVar2 = dhqnVar.m;
                etpzVar3 = dhqnVar.l;
                etpzVar = (etpz) dhqnVar.d;
                etqqVar = (etqq) dhqnVar.c;
                dhoa dhoaVar6 = (dhoa) dhqnVar.b;
                dhwzVar3 = (dhwz) dhqnVar.a;
                fctl.b(objF);
                z4 = z20;
                fcylVar = fcylVar2;
                dhoaVar3 = dhoaVar6;
                etqg etqgVar2 = (etqg) objF;
                etqgVar2.getClass();
                etpx etpxVar22 = etpzVar2.a;
                etpxVar22.copyOnWrite();
                etpy etpyVar8 = (etpy) etpxVar22.instance;
                etpy etpyVar22 = etpy.a;
                etpyVar8.d = etqgVar2;
                etpyVar8.b |= 2;
                dhqnVar.a = dhoaVar3;
                dhqnVar.b = etqqVar;
                dhqnVar.c = etpzVar;
                dhqnVar.d = etpzVar3;
                dhqnVar.l = null;
                dhqnVar.m = null;
                dhqnVar.e = z11;
                dhqnVar.f = z4;
                dhqnVar.g = z12;
                dhqnVar.k = 5;
                objF = dhwzVar3.c(dhqnVar);
                if (objF != fcylVar) {
                }
                break;
            case 5:
                z12 = dhqnVar.g;
                boolean z21 = dhqnVar.f;
                z11 = dhqnVar.e;
                etpz etpzVar7 = (etpz) dhqnVar.d;
                etpzVar5 = (etpz) dhqnVar.c;
                etqqVar2 = (etqq) dhqnVar.b;
                dhoaVar4 = (dhoa) dhqnVar.a;
                fctl.b(objF);
                z4 = z21;
                fcylVar = fcylVar2;
                etpzVar4 = etpzVar7;
                evqsVar = (evqs) objF;
                if (evqsVar != null) {
                }
                etqqVar2.getClass();
                etpx etpxVar42 = etpzVar4.a;
                etpxVar42.copyOnWrite();
                etpy etpyVar52 = (etpy) etpxVar42.instance;
                etpy etpyVar62 = etpy.a;
                etpyVar52.c = etqqVar2;
                etpyVar52.b |= 1;
                etqz etqzVar2 = (etqz) etra.a.createBuilder();
                etqzVar2.getClass();
                etqzVar2.copyOnWrite();
                ((etra) etqzVar2.instance).c = true;
                etqzVar2.copyOnWrite();
                ((etra) etqzVar2.instance).b = true;
                evsn evsnVarBuild62 = etqzVar2.build();
                evsnVarBuild62.getClass();
                etpxVar42.copyOnWrite();
                etpy etpyVar72 = (etpy) etpxVar42.instance;
                etpyVar72.f = (etra) evsnVarBuild62;
                etpyVar72.b |= 4;
                if (z4) {
                    etpxVar42.copyOnWrite();
                    ((etpy) etpxVar42.instance).g = i8 - 2;
                    evsn evsnVarBuild72 = etpzVar5.a.build();
                    evsnVarBuild72.getClass();
                    dhpy dhpyVar2 = this.f;
                    dhqo dhqoVar2 = new dhqo(this, (etpy) evsnVarBuild72, null);
                    dhqnVar.a = dhoaVar4;
                    dhqnVar.b = null;
                    dhqnVar.c = null;
                    dhqnVar.d = null;
                    dhqnVar.e = z11;
                    dhqnVar.k = 6;
                    objF = dhpyVar2.a(dhqoVar2, dhqnVar);
                    if (objF != fcylVar) {
                    }
                }
                return new dhqv(etqcVar, bArr);
            case 6:
                z13 = dhqnVar.e;
                dhoa dhoaVar7 = (dhoa) dhqnVar.a;
                fctl.b(objF);
                dhoaVar4 = dhoaVar7;
                fcylVar = fcylVar2;
                etqcVar = (etqc) objF;
                ((ekrd) this.a.h().h("com/google/android/libraries/abuse/hades/moirai/download/PersephoneGrpcBlobFetcher", "fetch", 128, "PersephoneGrpcBlobFetcher.kt")).t("Flag value of enableInclusionProofCheck is %s.", Boolean.valueOf(z13));
                if (z13) {
                    break;
                }
                bArr = null;
                return new dhqv(etqcVar, bArr);
            case 7:
                etqcVar2 = (etqc) dhqnVar.b;
                fctl.b(objF);
                bArr = (byte[]) objF;
                etqcVar = etqcVar2;
                return new dhqv(etqcVar, bArr);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
