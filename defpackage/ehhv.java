package defpackage;

import android.content.pm.ApplicationInfo;
import android.net.Uri;
import android.util.Log;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ehhv {
    public final int a;
    public final eosc b;
    public final diep c;
    public final Set d;
    public final ehgc e;
    public final fcsu f;
    public final fcsu g;
    public final dzyn h;
    public final fcsu i;
    public final ehig j;
    public final ehhs k;
    public final String l;
    public final dqme m;
    public final fdat n;
    public final fcsu o;
    public final Executor p;
    public final ejxr q;
    public final ecjh r;
    public final fcsu s;
    public final eooy t;
    public final fdae u;
    public final egpe v;
    public final String w;
    public final fctc x;
    public final fctc y;
    private final fctc z;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ehhv(int i, eosc eoscVar, diep diepVar, Set set, ehgc ehgcVar, fcsu fcsuVar, fcsu fcsuVar2, dzyn dzynVar, fcsu fcsuVar3, ehig ehigVar, ehhs ehhsVar, String str, final dqme dqmeVar, fdat fdatVar, fcsu fcsuVar4, Executor executor, ejxr ejxrVar, ecjh ecjhVar, fcsu fcsuVar5, eooy eooyVar, fdae fdaeVar) {
        eoscVar.getClass();
        diepVar.getClass();
        set.getClass();
        fcsuVar2.getClass();
        dzynVar.getClass();
        ehhsVar.getClass();
        str.getClass();
        this.a = i;
        this.b = eoscVar;
        this.c = diepVar;
        this.d = set;
        this.e = ehgcVar;
        this.f = fcsuVar;
        this.g = fcsuVar2;
        this.h = dzynVar;
        this.i = fcsuVar3;
        this.j = ehigVar;
        this.k = ehhsVar;
        this.l = str;
        this.m = dqmeVar;
        this.n = fdatVar;
        this.o = fcsuVar4;
        this.p = executor;
        this.q = ejxrVar;
        this.r = ecjhVar;
        this.s = fcsuVar5;
        this.t = eooyVar;
        this.u = fdaeVar;
        Boolean bool = true;
        bool.getClass();
        this.v = new egpe(new eooy() { // from class: ehgx
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Removed duplicated region for block: B:24:0x0141  */
            @Override // defpackage.eooy
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final ListenableFuture a() {
                ehhp ehhpVarG;
                Set setKeySet;
                eiiy.e();
                final ehhv ehhvVar = this.a;
                try {
                    ehhvVar.h.f.c();
                    int iB = ehhvVar.a().b(eryd.TIKTOK, ehhvVar.w);
                    if (iB != 0) {
                        ehhpVarG = new ehhp(null, iB);
                    } else {
                        String str2 = ehhvVar.a().c;
                        if (str2.length() != 0) {
                            String str3 = str2 + File.separator + ehhvVar.a().b;
                            try {
                                eaaq eaaqVar = new eaaq(ehhvVar.a().a, ehhvVar.l, (String) ehhvVar.u.invoke());
                                try {
                                    Object objC = ((ecev) ehhvVar.f.b()).c(new Uri.Builder().scheme("file").appendEncodedPath(File.separator + str3 + File.separator + eaaqVar.a()).build(), new ehht());
                                    objC.getClass();
                                    eaar eaarVar = (eaar) objC;
                                    dzzn dzznVar = (dzzn) dzzs.a.createBuilder();
                                    String strF = eaarVar.f();
                                    dzznVar.copyOnWrite();
                                    dzzs dzzsVar = (dzzs) dzznVar.instance;
                                    strF.getClass();
                                    dzzsVar.b |= 1;
                                    dzzsVar.c = strF;
                                    dzzo dzzoVar = (dzzo) dzzr.a.createBuilder();
                                    dzzoVar.copyOnWrite();
                                    dzzr dzzrVar = (dzzr) dzzoVar.instance;
                                    dzzrVar.c = dzzq.a(5);
                                    dzzrVar.b |= 1;
                                    dzznVar.copyOnWrite();
                                    dzzs dzzsVar2 = (dzzs) dzznVar.instance;
                                    dzzr dzzrVar2 = (dzzr) dzzoVar.build();
                                    dzzrVar2.getClass();
                                    dzzsVar2.d = dzzrVar2;
                                    dzzsVar2.b |= 2;
                                    ehhvVar.e(dzznVar);
                                    fdat fdatVar2 = ehhvVar.n;
                                    ekik ekikVar = eaarVar.b().b;
                                    ekikVar.getClass();
                                    Map mapG = eaarVar.g();
                                    ekgp ekgpVarB = ehhvVar.b(ekikVar, (mapG != null || (setKeySet = mapG.keySet()) == null) ? null : fcva.av(setKeySet));
                                    String strE = eaarVar.e();
                                    strE.getClass();
                                    evqs evqsVarD = eaarVar.d();
                                    long epochMilli = ehhvVar.c.f().toEpochMilli();
                                    evsn evsnVarBuild = dzznVar.build();
                                    evsnVarBuild.getClass();
                                    ehhpVarG = new ehhp((ehgf) fdatVar2.a(ekgpVarB, new ehhr(strE, evqsVarD, epochMilli, (dzzs) evsnVarBuild)), 0);
                                } catch (evtj e) {
                                    Log.e("MendelPackageState", "Failed to parse snapshot from shared storage for ".concat(ehhvVar.l), e);
                                    ehhpVarG = ehhvVar.g(9);
                                } catch (FileNotFoundException unused) {
                                    Log.w("MendelPackageState", "Shared storage file not found for ".concat(ehhvVar.l));
                                    ehhpVarG = new ehhp(null, 8);
                                }
                            } catch (dqmm e2) {
                                Log.e("MendelPackageState", "Failed to obtain account name for " + ehhvVar.l + ". Falling back on default values.", e2);
                                ehhpVarG = ehhvVar.g(12);
                            }
                        } else {
                            ApplicationInfo applicationInfo = (ApplicationInfo) ehhvVar.g.b();
                            if (applicationInfo == null) {
                                ehhpVarG = ehhvVar.g(7);
                            } else {
                                str2 = ehhvVar.e.a(ehhvVar.l) ? applicationInfo.deviceProtectedDataDir : applicationInfo.dataDir;
                                str2.getClass();
                                String str32 = str2 + File.separator + ehhvVar.a().b;
                                eaaq eaaqVar2 = new eaaq(ehhvVar.a().a, ehhvVar.l, (String) ehhvVar.u.invoke());
                                Object objC2 = ((ecev) ehhvVar.f.b()).c(new Uri.Builder().scheme("file").appendEncodedPath(File.separator + str32 + File.separator + eaaqVar2.a()).build(), new ehht());
                                objC2.getClass();
                                eaar eaarVar2 = (eaar) objC2;
                                dzzn dzznVar2 = (dzzn) dzzs.a.createBuilder();
                                String strF2 = eaarVar2.f();
                                dzznVar2.copyOnWrite();
                                dzzs dzzsVar3 = (dzzs) dzznVar2.instance;
                                strF2.getClass();
                                dzzsVar3.b |= 1;
                                dzzsVar3.c = strF2;
                                dzzo dzzoVar2 = (dzzo) dzzr.a.createBuilder();
                                dzzoVar2.copyOnWrite();
                                dzzr dzzrVar3 = (dzzr) dzzoVar2.instance;
                                dzzrVar3.c = dzzq.a(5);
                                dzzrVar3.b |= 1;
                                dzznVar2.copyOnWrite();
                                dzzs dzzsVar22 = (dzzs) dzznVar2.instance;
                                dzzr dzzrVar22 = (dzzr) dzzoVar2.build();
                                dzzrVar22.getClass();
                                dzzsVar22.d = dzzrVar22;
                                dzzsVar22.b |= 2;
                                ehhvVar.e(dzznVar2);
                                fdat fdatVar22 = ehhvVar.n;
                                ekik ekikVar2 = eaarVar2.b().b;
                                ekikVar2.getClass();
                                Map mapG2 = eaarVar2.g();
                                if (mapG2 != null) {
                                    ekgp ekgpVarB2 = ehhvVar.b(ekikVar2, (mapG2 != null || (setKeySet = mapG2.keySet()) == null) ? null : fcva.av(setKeySet));
                                    String strE2 = eaarVar2.e();
                                    strE2.getClass();
                                    evqs evqsVarD2 = eaarVar2.d();
                                    long epochMilli2 = ehhvVar.c.f().toEpochMilli();
                                    evsn evsnVarBuild2 = dzznVar2.build();
                                    evsnVarBuild2.getClass();
                                    ehhpVarG = new ehhp((ehgf) fdatVar22.a(ekgpVarB2, new ehhr(strE2, evqsVarD2, epochMilli2, (dzzs) evsnVarBuild2)), 0);
                                }
                            }
                        }
                    }
                } catch (Exception e3) {
                    Log.e("MendelPackageState", "Failed to read shared file for ".concat(ehhvVar.l), e3);
                    ehhpVarG = ehhvVar.g(10);
                }
                ehgf ehgfVar = ehhpVarG.a;
                if (ehgfVar != null) {
                    eaer.b();
                    ehhvVar.b.execute(eiid.k(new Runnable() { // from class: ehgu
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.lang.Runnable
                        public final void run() {
                            final ehhv ehhvVar2 = ehhvVar;
                            try {
                                if (((ejwi) ((eyig) ehhvVar2.i).a).g()) {
                                    ehhvVar2.h.h.a(eryd.TIKTOK, false, new eaea() { // from class: ehgq
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.eaea
                                        public final boolean a(List list) {
                                            ehhv ehhvVar3;
                                            list.getClass();
                                            ArrayList<String> arrayList = new ArrayList();
                                            Iterator it = list.iterator();
                                            while (true) {
                                                ehhvVar3 = ehhvVar2;
                                                if (!it.hasNext()) {
                                                    break;
                                                }
                                                Object next = it.next();
                                                ehig ehigVar2 = ehhvVar3.j;
                                                ((String) next).getClass();
                                                ehigVar2.a();
                                                arrayList.add(next);
                                            }
                                            if (arrayList.isEmpty()) {
                                                return false;
                                            }
                                            for (String str4 : arrayList) {
                                                ehhs ehhsVar2 = ehhvVar3.k;
                                                str4.getClass();
                                                if (ehhsVar2.a.contains(str4)) {
                                                    return true;
                                                }
                                            }
                                            return false;
                                        }
                                    });
                                }
                            } catch (Throwable th) {
                                ((ekrd) ((ekrd) ((ekrg) ehhvVar2.y.a()).i()).g(th).h("com/google/apps/tiktok/experiments/phenotype/MendelPackageState", "registerFlagUpdateListener$lambda$25", 553, "MendelPackageState.kt")).q("Failed to register flag update listener");
                            }
                        }
                    }));
                    return eork.i(ehgfVar);
                }
                eaer.a();
                final int i2 = ehhpVarG.b;
                eiju eijuVarG = eiju.g(ehhvVar.r.a());
                final ehhu ehhuVar = new ehhu(ehhvVar);
                eooz eoozVar = new eooz() { // from class: ehhi
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    /* JADX WARN: Type inference failed for: r2v1, types: [com.google.common.util.concurrent.ListenableFuture, java.lang.Object] */
                    @Override // defpackage.eooz
                    public final ListenableFuture a(Object obj) {
                        return ehhuVar.invoke(obj);
                    }
                };
                eoqg eoqgVar = eoqg.a;
                final eiju eijuVarI = eijuVarG.i(eoozVar, eoqgVar);
                return eork.b(eijuVarI).a(eiid.l(new Callable() { // from class: ehhj
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.concurrent.Callable
                    public final Object call() throws ExecutionException {
                        ehdh ehdhVarA;
                        ekgp ekgpVarC;
                        eiju eijuVar = eijuVarI;
                        ehhv ehhvVar2 = ehhvVar;
                        try {
                            Object objQ = eork.q(eijuVar);
                            objQ.getClass();
                            ehdhVarA = (ehdh) objQ;
                        } catch (ExecutionException e4) {
                            if (!(e4.getCause() instanceof IOException) || (e4.getCause() instanceof ecfr)) {
                                throw e4;
                            }
                            ehdg ehdgVar = (ehdg) ehdh.a.createBuilder();
                            ehdgVar.getClass();
                            ehdhVarA = ehdi.a(ehdgVar);
                        }
                        int i3 = i2;
                        dzzo dzzoVar3 = (dzzo) dzzr.a.createBuilder();
                        dzzoVar3.copyOnWrite();
                        dzzr dzzrVar4 = (dzzr) dzzoVar3.instance;
                        dzzrVar4.c = dzzq.a(4);
                        dzzrVar4.b |= 1;
                        if (i3 != 0) {
                            dzzoVar3.copyOnWrite();
                            dzzr dzzrVar5 = (dzzr) dzzoVar3.instance;
                            dzzrVar5.d = dzzp.a(i3);
                            dzzrVar5.b |= 2;
                        }
                        try {
                            ekgpVarC = ehhvVar2.c(ehdhVarA);
                        } catch (evtj e5) {
                            Log.e("MendelPackageState", "Failed to parse flag", e5);
                            ehdg ehdgVar2 = (ehdg) ehdh.a.createBuilder();
                            ehdgVar2.getClass();
                            ehdhVarA = ehdi.a(ehdgVar2);
                            dzzoVar3.copyOnWrite();
                            dzzr dzzrVar6 = (dzzr) dzzoVar3.instance;
                            dzzrVar6.c = dzzq.a(3);
                            dzzrVar6.b |= 1;
                            dzzoVar3.copyOnWrite();
                            dzzr dzzrVar7 = (dzzr) dzzoVar3.instance;
                            dzzrVar7.d = dzzp.a(13);
                            dzzrVar7.b |= 2;
                            ekgpVarC = ehhvVar2.c(ehdhVarA);
                        } catch (RuntimeException e6) {
                            Log.e("MendelPackageState", "Failed to parse flag", e6);
                            ehdg ehdgVar3 = (ehdg) ehdh.a.createBuilder();
                            ehdgVar3.getClass();
                            ehdhVarA = ehdi.a(ehdgVar3);
                            dzzoVar3.copyOnWrite();
                            dzzr dzzrVar8 = (dzzr) dzzoVar3.instance;
                            dzzrVar8.c = dzzq.a(3);
                            dzzrVar8.b |= 1;
                            dzzoVar3.copyOnWrite();
                            dzzr dzzrVar9 = (dzzr) dzzoVar3.instance;
                            dzzrVar9.d = dzzp.a(11);
                            dzzrVar9.b |= 2;
                            ekgpVarC = ehhvVar2.c(ehdhVarA);
                        }
                        dzzn dzznVar3 = (dzzn) dzzs.a.createBuilder();
                        dzznVar3.copyOnWrite();
                        dzzs dzzsVar4 = (dzzs) dzznVar3.instance;
                        dzzr dzzrVar10 = (dzzr) dzzoVar3.build();
                        dzzrVar10.getClass();
                        dzzsVar4.d = dzzrVar10;
                        dzzsVar4.b |= 2;
                        ehhvVar2.e(dzznVar3);
                        return (ehgf) ehhvVar2.n.a(ekgpVarC, ehhq.a(ehdhVarA, dzznVar3, ehhvVar2.a()));
                    }
                }), eoqgVar);
            }
        }, new Executor() { // from class: ehgy
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                dqmeVar.d(runnable);
            }
        });
        String strB = dzyc.b(str);
        strB.getClass();
        this.w = strB;
        this.x = fctd.a(new fdae() { // from class: ehgz
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                ehhv ehhvVar = this.a;
                return Boolean.valueOf(ehhvVar.d.contains(ehhvVar.w));
            }
        });
        this.z = fctd.a(new fdae() { // from class: ehha
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                ehhv ehhvVar = this.a;
                return ehhvVar.h.f.a(ehhvVar.e.a(ehhvVar.l));
            }
        });
        this.y = fctd.a(new fdae() { // from class: ehhb
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return ekrg.c("com/google/apps/tiktok/experiments/phenotype/MendelPackageState");
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eaet a() {
        Object objA = this.z.a();
        objA.getClass();
        return (eaet) objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ekgp b(ekik ekikVar, Set set) {
        int i;
        ehds ehdsVarA;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Object objB = this.o.b();
        objB.getClass();
        ehdt ehdtVar = (ehdt) objB;
        ekqg ekqgVarListIterator = ekikVar.listIterator();
        ekqgVarListIterator.getClass();
        while (ekqgVarListIterator.hasNext()) {
            final eaam eaamVar = (eaam) ekqgVarListIterator.next();
            String strC = eaamVar.c();
            final ehds ehdsVarA2 = ehdtVar.a(strC);
            if (ehdsVarA2 != null) {
                eaamVar.getClass();
                int i2 = ehdsVarA2.b;
                int i3 = i2 - 1;
                if (i3 == 0) {
                    if (eaamVar.c != 2) {
                        throw new IllegalStateException("Attempting to set a " + ((Object) ehdk.a(i2)) + " type flag with a " + eaamVar.c + " type");
                    }
                    if (set != null) {
                    }
                    i = eaamVar.c;
                    if (i != 0) {
                    }
                    linkedHashMap.put(strC, ehdsVarA);
                } else if (i3 == 1) {
                    int i4 = eaamVar.c;
                    if (i4 != 1 && i4 != 0) {
                        throw new IllegalStateException("Attempting to set a " + ((Object) ehdk.a(i2)) + " type flag with a " + eaamVar.c + " type");
                    }
                    if (set != null) {
                    }
                    i = eaamVar.c;
                    if (i != 0) {
                    }
                    linkedHashMap.put(strC, ehdsVarA);
                } else if (i3 == 2) {
                    if (eaamVar.c != 3) {
                        throw new IllegalStateException("Attempting to set a " + ((Object) ehdk.a(i2)) + " type flag with a " + eaamVar.c + " type");
                    }
                    if (set != null) {
                    }
                    i = eaamVar.c;
                    if (i != 0) {
                    }
                    linkedHashMap.put(strC, ehdsVarA);
                } else if (i3 == 3) {
                    if (eaamVar.c != 4) {
                        throw new IllegalStateException("Attempting to set a " + ((Object) ehdk.a(i2)) + " type flag with a " + eaamVar.c + " type");
                    }
                    if (set != null) {
                    }
                    i = eaamVar.c;
                    if (i != 0) {
                    }
                    linkedHashMap.put(strC, ehdsVarA);
                } else if (i3 != 4) {
                    if (eaamVar.c != 5) {
                        throw new IllegalStateException("Attempting to set a " + ((Object) ehdk.a(i2)) + " type flag with a " + eaamVar.c + " type");
                    }
                    if (set != null) {
                        set.contains(strC);
                    }
                    i = eaamVar.c;
                    if (i != 0) {
                        ehdsVarA = ehdr.a(false);
                    } else if (i == 1) {
                        ehdsVarA = ehdr.a(true);
                    } else if (i == 2) {
                        ejwl.l(i == 2);
                        ehdsVarA = ehdr.c(eaamVar.d);
                    } else if (i == 3) {
                        ejwl.l(i == 3);
                        ehdsVarA = ehdr.b(Double.longBitsToDouble(eaamVar.d));
                    } else if (i == 4) {
                        ejwl.l(i == 4);
                        Object obj = eaamVar.e;
                        obj.getClass();
                        String str = (String) obj;
                        str.getClass();
                        ehdsVarA = ehdr.e(str);
                    } else {
                        if (i != 5) {
                            throw new IllegalStateException(a.g(i, "Invalid type "));
                        }
                        evuh evuhVar = ehdsVarA2.a;
                        ehdsVarA = evuhVar == null ? new ehds(new fdae() { // from class: ehhc
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                Object objA = eaamVar.a();
                                if (objA instanceof evqs) {
                                    return (evqs) objA;
                                }
                                objA.getClass();
                                return evqs.x((byte[]) objA);
                            }
                        }, 5) : ehdr.d(new fdae() { // from class: ehhd
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                eaam eaamVar2 = eaamVar;
                                ehds ehdsVar = ehdsVarA2;
                                try {
                                    evuh evuhVar2 = ehdsVar.a;
                                    evuhVar2.getClass();
                                    evug evugVarNewBuilderForType = evuhVar2.newBuilderForType();
                                    evugVarNewBuilderForType.getClass();
                                    Object objA = eaamVar2.a();
                                    if (objA instanceof evqs) {
                                        Object objA2 = eaamVar2.a();
                                        objA2.getClass();
                                        evugVarNewBuilderForType.mergeFrom((evqs) objA2);
                                    } else {
                                        if (!(objA instanceof byte[])) {
                                            Class<?> cls = eaamVar2.a().getClass();
                                            int i5 = fdcj.a;
                                            throw new IllegalStateException(a.l(new fdbi(cls), "Invalid type "));
                                        }
                                        Object objA3 = eaamVar2.a();
                                        objA3.getClass();
                                        evugVarNewBuilderForType.mergeFrom((byte[]) objA3);
                                    }
                                    evuh evuhVarBuild = evugVarNewBuilderForType.build();
                                    evuhVarBuild.getClass();
                                    return evuhVarBuild;
                                } catch (evtj e) {
                                    Log.e("MendelPackageState", "Failed to parse flag", e);
                                    return ehdsVar.c();
                                } catch (RuntimeException e2) {
                                    Log.e("MendelPackageState", "Failed to parse flag", e2);
                                    return ehdsVar.c();
                                }
                            }
                        }, evuhVar);
                    }
                    linkedHashMap.put(strC, ehdsVarA);
                } else {
                    if (eaamVar.c != 5) {
                        throw new IllegalStateException("Attempting to set a " + ((Object) ehdk.a(i2)) + " type flag with a " + eaamVar.c + " type");
                    }
                    if (set != null) {
                    }
                    i = eaamVar.c;
                    if (i != 0) {
                    }
                    linkedHashMap.put(strC, ehdsVarA);
                }
            }
        }
        ekqg ekqgVarListIterator2 = ehdtVar.b().listIterator();
        ekqgVarListIterator2.getClass();
        while (ekqgVarListIterator2.hasNext()) {
            String str2 = (String) ekqgVarListIterator2.next();
            if (!linkedHashMap.containsKey(str2)) {
                ehds ehdsVarA3 = ehdtVar.a(str2);
                ehdsVarA3.getClass();
                linkedHashMap.put(str2, ehdsVarA3);
            }
        }
        return ekfv.e(linkedHashMap);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ekgp c(ehdh ehdhVar) {
        ehds ehdsVarC;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Object objB = this.o.b();
        objB.getClass();
        ehdt ehdtVar = (ehdt) objB;
        for (final ehdl ehdlVar : ehdhVar.f) {
            final ehds ehdsVarA = ehdtVar.a(ehdlVar.e);
            if (ehdsVarA != null) {
                int i = ehdlVar.c;
                if (ehdk.b(i) != ehdsVarA.b) {
                    throw new IllegalStateException("Attempting to set a " + ehdsVarA + " type flag with a " + ((Object) ehdk.a(ehdk.b(i))) + " value");
                }
                String str = ehdlVar.e;
                ehdlVar.getClass();
                int iB = ehdk.b(i);
                if (iB == 0) {
                    throw null;
                }
                switch (iB - 1) {
                    case 0:
                        ehdsVarC = ehdr.c(i == 1 ? ((Long) ehdlVar.d).longValue() : 0L);
                        break;
                    case 1:
                        ehdsVarC = ehdr.a(i == 2 ? ((Boolean) ehdlVar.d).booleanValue() : false);
                        break;
                    case 2:
                        ehdsVarC = ehdr.b(i == 3 ? ((Double) ehdlVar.d).doubleValue() : 0.0d);
                        break;
                    case 3:
                        String str2 = i == 4 ? (String) ehdlVar.d : "";
                        str2.getClass();
                        ehdsVarC = ehdr.e(str2);
                        break;
                    case 4:
                        ehdsVarC = new ehds(new fdae() { // from class: ehhk
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                ehdl ehdlVar2 = ehdlVar;
                                evqs evqsVar = ehdlVar2.c == 5 ? (evqs) ehdlVar2.d : evqs.b;
                                evqsVar.getClass();
                                return evqsVar;
                            }
                        }, 5);
                        break;
                    case 5:
                        fdae fdaeVar = new fdae() { // from class: ehhl
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                ehds ehdsVar = ehdsVarA;
                                ehdl ehdlVar2 = ehdlVar;
                                try {
                                    evuh evuhVar = ehdsVar.a;
                                    evuhVar.getClass();
                                    evuh evuhVarBuild = evuhVar.newBuilderForType().mergeFrom(ehdlVar2.c == 6 ? (evqs) ehdlVar2.d : evqs.b).build();
                                    evuhVarBuild.getClass();
                                    return evuhVarBuild;
                                } catch (evtj e) {
                                    Log.e("MendelPackageState", "Failed to parse flag", e);
                                    return ehdsVar.c();
                                } catch (RuntimeException e2) {
                                    Log.e("MendelPackageState", "Failed to parse flag", e2);
                                    return ehdsVar.c();
                                }
                            }
                        };
                        evuh evuhVar = ehdsVarA.a;
                        evuhVar.getClass();
                        ehdsVarC = ehdr.d(fdaeVar, evuhVar);
                        break;
                    case 6:
                        throw new IllegalStateException("No known flag type");
                    default:
                        throw new fctg();
                }
                linkedHashMap.put(str, ehdsVarC);
            }
        }
        ekqg ekqgVarListIterator = ehdtVar.b().listIterator();
        ekqgVarListIterator.getClass();
        while (ekqgVarListIterator.hasNext()) {
            String str3 = (String) ekqgVarListIterator.next();
            if (!linkedHashMap.containsKey(str3)) {
                ehds ehdsVarA2 = ehdtVar.a(str3);
                ehdsVarA2.getClass();
                linkedHashMap.put(str3, ehdsVarA2);
            }
        }
        return ekfv.e(linkedHashMap);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ListenableFuture d() {
        egpe egpeVar = this.v;
        return egpeVar.e() ? egpeVar.c() : this.m.a(this.b, new eooy() { // from class: ehgw
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooy
            public final ListenableFuture a() {
                return this.a.v.c();
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(dzzn dzznVar) {
        if (a().d) {
            String str = this.l;
            dzznVar.copyOnWrite();
            dzzs dzzsVar = (dzzs) dzznVar.instance;
            dzzs dzzsVar2 = dzzs.a;
            dzzsVar.b |= 4;
            dzzsVar.e = str;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean f() {
        try {
            egpe egpeVar = this.v;
            if (egpeVar.e()) {
                return ((ehgf) eork.q(egpeVar.c())).d();
            }
            return false;
        } catch (ExecutionException unused) {
            return false;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ehhp g(int i) {
        dzzn dzznVar = (dzzn) dzzs.a.createBuilder();
        dzzo dzzoVar = (dzzo) dzzr.a.createBuilder();
        dzzoVar.copyOnWrite();
        dzzr dzzrVar = (dzzr) dzzoVar.instance;
        dzzrVar.c = dzzq.a(3);
        dzzrVar.b |= 1;
        dzzoVar.copyOnWrite();
        dzzr dzzrVar2 = (dzzr) dzzoVar.instance;
        dzzrVar2.d = dzzp.a(i);
        dzzrVar2.b |= 2;
        dzznVar.copyOnWrite();
        dzzs dzzsVar = (dzzs) dzznVar.instance;
        dzzr dzzrVar3 = (dzzr) dzzoVar.build();
        dzzrVar3.getClass();
        dzzsVar.d = dzzrVar3;
        dzzsVar.b |= 2;
        e(dzznVar);
        ekoo ekooVar = ekoo.c;
        ekooVar.getClass();
        ekgp ekgpVarB = b(ekooVar, fcvq.a);
        evqs evqsVar = evqs.b;
        long epochMilli = this.c.f().toEpochMilli();
        evsn evsnVarBuild = dzznVar.build();
        evsnVarBuild.getClass();
        return new ehhp((ehgf) this.n.a(ekgpVarB, new ehhr("", evqsVar, epochMilli, (dzzs) evsnVarBuild)), i);
    }
}
