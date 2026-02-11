package defpackage;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.common.GooglePlayServicesManifestException;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.concurrent.Callable;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ehje implements eyif {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ehlj a(final eaaa eaaaVar, final ehis ehisVar, final ebbw ebbwVar, ejwi ejwiVar) {
        eaaaVar.getClass();
        return new ehlj() { // from class: ehja
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
            @Override // defpackage.ehlj
            public final ListenableFuture a() throws IOException {
                final ehis ehisVar2 = ehisVar;
                if (!ehjc.a(ebbwVar)) {
                    return eorv.a;
                }
                final ehjb ehjbVar = new ehjb(eaaaVar);
                eieu eieuVarJ = eiiy.j("Registering packages with phenotype", eiey.a);
                try {
                    ekhx ekhxVarKeySet = ((ekgp) ehisVar2.f).keySet();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : ekhxVarKeySet) {
                        Boolean bool = true;
                        bool.getClass();
                        arrayList.add(obj);
                    }
                    ArrayList arrayList2 = new ArrayList(fcva.p(arrayList, 10));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        final String strA = ehisVar2.m.a((String) it.next());
                        final ehiw ehiwVar = ehisVar2.l;
                        ListenableFuture listenableFutureSubmit = ehiwVar.c.submit(eiid.l(new Callable() { // from class: ehit
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                ServiceInfo serviceInfo;
                                ekgp ekgpVarB;
                                ehiw ehiwVar2 = ehiwVar;
                                final eafw eafwVar = new eafw(ehiwVar2.b);
                                Map map = eafwVar.b;
                                final String packageName = ehiwVar2.a.getPackageName();
                                eafv eafvVar = (eafv) map.get(packageName);
                                if (eafvVar == null) {
                                    eafvVar = new eafv(eafwVar, packageName, new eafr(new ejxr() { // from class: eafq
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.ejxr
                                        public final Object get() {
                                            eafw eafwVar2 = eafwVar;
                                            String str = packageName;
                                            try {
                                                return Integer.valueOf(eafwVar2.a.getPackageInfo(str, 0).versionCode);
                                            } catch (PackageManager.NameNotFoundException unused) {
                                                Log.w("PhenotypeResourceReader", "Failed to find version of package ".concat(String.valueOf(str)));
                                                return null;
                                            }
                                        }
                                    }));
                                    map.put(packageName, eafvVar);
                                }
                                int i = ekgb.d;
                                ekfw ekfwVar = new ekfw();
                                Intent intent = new Intent("com.google.android.libraries.phenotype.registration.PhenotypeMetadataHolderService");
                                String str = eafvVar.a;
                                loop0: while (true) {
                                    serviceInfo = null;
                                    for (ResolveInfo resolveInfo : eafvVar.e.a.queryIntentServices(intent.setPackage(str), 787072)) {
                                        if (serviceInfo == null) {
                                            if (resolveInfo.serviceInfo == null || resolveInfo.serviceInfo.metaData == null || !"com.google.android.libraries.phenotype.registration.PhenotypeMetadataHolderService".equals(resolveInfo.serviceInfo.name)) {
                                                break;
                                            }
                                            serviceInfo = resolveInfo.serviceInfo;
                                        }
                                    }
                                }
                                if (serviceInfo == null) {
                                    Log.i("PhenotypeResourceReader", "unable to find any Phenotype resource metadata for ".concat(String.valueOf(str)));
                                    ekgpVarB = ekoj.a;
                                } else {
                                    csq csqVar = new csq();
                                    csq csqVar2 = new csq();
                                    Bundle bundle = serviceInfo.metaData;
                                    for (String str2 : bundle.keySet()) {
                                        boolean zStartsWith = str2.startsWith("com.google.android.gms.phenotype.registration.binarypb:");
                                        boolean zStartsWith2 = str2.startsWith("com.google.android.gms.phenotype.heterodyne_info.binarypb:");
                                        if (zStartsWith || zStartsWith2) {
                                            int i2 = bundle.getInt(str2, 0);
                                            if (i2 != 0) {
                                                String str3 = (String) ekis.h(ejxk.b(':').g(str2), 1);
                                                if (zStartsWith) {
                                                    csqVar.put(str3, Integer.valueOf(i2));
                                                } else {
                                                    csqVar2.put(str3, Integer.valueOf(i2));
                                                }
                                            }
                                        }
                                    }
                                    ekgi ekgiVarH = ekgp.h(csqVar.d);
                                    for (Map.Entry entry : csqVar.entrySet()) {
                                        String str4 = (String) entry.getKey();
                                        ekgiVarH.i(str4, new eafu(eafvVar, str4, ((Integer) entry.getValue()).intValue(), ((Integer) csqVar2.getOrDefault(str4, 0)).intValue()));
                                    }
                                    ekgpVarB = ekgiVarH.b();
                                }
                                ekqg ekqgVarListIterator = ekgpVarB.values().listIterator();
                                while (ekqgVarListIterator.hasNext()) {
                                    eryi eryiVar = (eryi) ((eafu) ekqgVarListIterator.next()).b.get();
                                    if (eryiVar != null) {
                                        ekfwVar.h(eryiVar);
                                    }
                                }
                                String str5 = strA;
                                ekgb ekgbVarG = ekfwVar.g();
                                final fdap fdapVar = new fdap() { // from class: ehiu
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.fdap
                                    public final Object invoke(Object obj2) {
                                        eryi eryiVar2 = (eryi) obj2;
                                        eryiVar2.getClass();
                                        return eryiVar2.g;
                                    }
                                };
                                return (eryi) ekmi.d(ekgbVarG, new ejvr() { // from class: ehiv
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.ejvr
                                    public final Object apply(Object obj2) {
                                        return fdapVar.invoke(obj2);
                                    }
                                }).get(str5);
                            }
                        }));
                        listenableFutureSubmit.getClass();
                        final fdap fdapVar = new fdap() { // from class: ehii
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            /* JADX WARN: Removed duplicated region for block: B:29:0x0082  */
                            /* JADX WARN: Removed duplicated region for block: B:30:0x0089  */
                            @Override // defpackage.fdap
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public final Object invoke(Object obj2) {
                                int iIntValue;
                                int i;
                                ListenableFuture listenableFutureI;
                                evqs evqsVar;
                                final ehis ehisVar3 = ehisVar2;
                                eryi eryiVar = (eryi) obj2;
                                Map map = (Map) ehisVar3.g.b();
                                final String str = strA;
                                eooy eooyVar = (eooy) map.get(str);
                                boolean z = eooyVar != null || ((Map) ehisVar3.h.b()).containsKey(str) || ((Map) ehisVar3.i.b()).containsKey(str);
                                byte[] bArrI = null;
                                if (eryiVar != null && !z) {
                                    try {
                                    } catch (GooglePlayServicesManifestException e) {
                                        Log.e("MendelPackageState", "Failed to check if declarative registration is supported", e);
                                    }
                                    if (((eaaa) ehisVar3.a.b()).i()) {
                                        evtg evtgVar = eryiVar.i;
                                        evtgVar.getClass();
                                        if (ekfv.f(evtgVar).containsAll(ehisVar3.e)) {
                                            return eork.i(null);
                                        }
                                    }
                                }
                                if (eryiVar == null) {
                                    iIntValue = ehisVar3.d;
                                } else {
                                    if (eryiVar.c != 2) {
                                        i = 0;
                                        if (eooyVar == null) {
                                            listenableFutureI = eika.i(eooyVar, ehisVar3.b);
                                        } else {
                                            if (eryiVar != null && (evqsVar = eryiVar.j) != null) {
                                                bArrI = evqsVar.I();
                                            }
                                            listenableFutureI = eork.i(bArrI);
                                        }
                                        final ehiq ehiqVar = new ehiq(ehjbVar, str, i, ehisVar3, eryiVar);
                                        final ListenableFuture listenableFutureK = eika.k(listenableFutureI, new eooz() { // from class: ehih
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            /* JADX WARN: Type inference failed for: r2v1, types: [com.google.common.util.concurrent.ListenableFuture, java.lang.Object] */
                                            @Override // defpackage.eooz
                                            public final ListenableFuture a(Object obj3) {
                                                return ehiqVar.invoke(obj3);
                                            }
                                        }, ehisVar3.b);
                                        eijz eijzVarB = eika.b(listenableFutureK);
                                        eooy eooyVar2 = new eooy() { // from class: ehil
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.eooy
                                            public final ListenableFuture a() {
                                                eooy eooyVarB;
                                                eooy eooyVarA;
                                                final ehie ehieVar = ehisVar3.j;
                                                final String strA2 = ehieVar.e.a(str);
                                                eooy eooyVar3 = (eooy) ((Map) ehieVar.b.b()).get(strA2);
                                                ehix ehixVar = (ehix) ((Map) ehieVar.c.b()).get(strA2);
                                                final ListenableFuture listenableFutureJ = null;
                                                final ListenableFuture listenableFutureI2 = eooyVar3 != null ? eika.i(eooyVar3, ehieVar.d) : (ehixVar == null || (eooyVarB = ehixVar.b()) == null) ? null : eika.i(eooyVarB, ehieVar.d);
                                                if (ehixVar != null && (eooyVarA = ehixVar.a()) != null) {
                                                    ListenableFuture listenableFutureI3 = eika.i(eooyVarA, ehieVar.d);
                                                    final ehid ehidVar = ehid.a;
                                                    listenableFutureJ = eika.j(listenableFutureI3, new ejvr() { // from class: ehib
                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        @Override // defpackage.ejvr
                                                        public final Object apply(Object obj3) {
                                                            return ehidVar.invoke(obj3);
                                                        }
                                                    }, eoqg.a);
                                                }
                                                if (listenableFutureI2 == null && listenableFutureJ == null) {
                                                    return eorv.a;
                                                }
                                                LinkedHashSet linkedHashSet = new LinkedHashSet();
                                                fcur.R(new ListenableFuture[]{listenableFutureI2, listenableFutureJ}, linkedHashSet);
                                                return eika.a(linkedHashSet).b(new eooy() { // from class: ehic
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // defpackage.eooy
                                                    public final ListenableFuture a() {
                                                        ListenableFuture listenableFuture = listenableFutureI2;
                                                        eryf eryfVar = listenableFuture != null ? (eryf) eork.q(listenableFuture) : null;
                                                        ListenableFuture listenableFuture2 = listenableFutureJ;
                                                        byte[] bArr = listenableFuture2 != null ? (byte[]) eork.q(listenableFuture2) : null;
                                                        if (eryfVar == null) {
                                                            return eork.i(null);
                                                        }
                                                        String str2 = strA2;
                                                        ehie ehieVar2 = ehieVar;
                                                        return bArr == null ? ehieVar2.a.g(str2, eryfVar) : ehieVar2.a.h(str2, eryfVar, bArr);
                                                    }
                                                }, eoqg.a);
                                            }
                                        };
                                        eoqg eoqgVar = eoqg.a;
                                        return eika.d(listenableFutureK, eijzVarB.b(eooyVar2, eoqgVar)).a(new Callable() { // from class: ehim
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.concurrent.Callable
                                            public final Object call() {
                                                return eork.q(listenableFutureK);
                                            }
                                        }, eoqgVar);
                                    }
                                    iIntValue = ((Integer) eryiVar.d).intValue();
                                }
                                i = iIntValue;
                                if (eooyVar == null) {
                                }
                                final fdap ehiqVar2 = new ehiq(ehjbVar, str, i, ehisVar3, eryiVar);
                                final ListenableFuture listenableFutureK2 = eika.k(listenableFutureI, new eooz() { // from class: ehih
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    /* JADX WARN: Type inference failed for: r2v1, types: [com.google.common.util.concurrent.ListenableFuture, java.lang.Object] */
                                    @Override // defpackage.eooz
                                    public final ListenableFuture a(Object obj3) {
                                        return ehiqVar2.invoke(obj3);
                                    }
                                }, ehisVar3.b);
                                eijz eijzVarB2 = eika.b(listenableFutureK2);
                                eooy eooyVar22 = new eooy() { // from class: ehil
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.eooy
                                    public final ListenableFuture a() {
                                        eooy eooyVarB;
                                        eooy eooyVarA;
                                        final ehie ehieVar = ehisVar3.j;
                                        final String strA2 = ehieVar.e.a(str);
                                        eooy eooyVar3 = (eooy) ((Map) ehieVar.b.b()).get(strA2);
                                        ehix ehixVar = (ehix) ((Map) ehieVar.c.b()).get(strA2);
                                        final ListenableFuture listenableFutureJ = null;
                                        final ListenableFuture listenableFutureI2 = eooyVar3 != null ? eika.i(eooyVar3, ehieVar.d) : (ehixVar == null || (eooyVarB = ehixVar.b()) == null) ? null : eika.i(eooyVarB, ehieVar.d);
                                        if (ehixVar != null && (eooyVarA = ehixVar.a()) != null) {
                                            ListenableFuture listenableFutureI3 = eika.i(eooyVarA, ehieVar.d);
                                            final fdap ehidVar = ehid.a;
                                            listenableFutureJ = eika.j(listenableFutureI3, new ejvr() { // from class: ehib
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // defpackage.ejvr
                                                public final Object apply(Object obj3) {
                                                    return ehidVar.invoke(obj3);
                                                }
                                            }, eoqg.a);
                                        }
                                        if (listenableFutureI2 == null && listenableFutureJ == null) {
                                            return eorv.a;
                                        }
                                        LinkedHashSet linkedHashSet = new LinkedHashSet();
                                        fcur.R(new ListenableFuture[]{listenableFutureI2, listenableFutureJ}, linkedHashSet);
                                        return eika.a(linkedHashSet).b(new eooy() { // from class: ehic
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.eooy
                                            public final ListenableFuture a() {
                                                ListenableFuture listenableFuture = listenableFutureI2;
                                                eryf eryfVar = listenableFuture != null ? (eryf) eork.q(listenableFuture) : null;
                                                ListenableFuture listenableFuture2 = listenableFutureJ;
                                                byte[] bArr = listenableFuture2 != null ? (byte[]) eork.q(listenableFuture2) : null;
                                                if (eryfVar == null) {
                                                    return eork.i(null);
                                                }
                                                String str2 = strA2;
                                                ehie ehieVar2 = ehieVar;
                                                return bArr == null ? ehieVar2.a.g(str2, eryfVar) : ehieVar2.a.h(str2, eryfVar, bArr);
                                            }
                                        }, eoqg.a);
                                    }
                                };
                                eoqg eoqgVar2 = eoqg.a;
                                return eika.d(listenableFutureK2, eijzVarB2.b(eooyVar22, eoqgVar2)).a(new Callable() { // from class: ehim
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.concurrent.Callable
                                    public final Object call() {
                                        return eork.q(listenableFutureK2);
                                    }
                                }, eoqgVar2);
                            }
                        };
                        ListenableFuture listenableFutureK = eika.k(listenableFutureSubmit, new eooz() { // from class: ehij
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            /* JADX WARN: Type inference failed for: r2v1, types: [com.google.common.util.concurrent.ListenableFuture, java.lang.Object] */
                            @Override // defpackage.eooz
                            public final ListenableFuture a(Object obj2) {
                                return fdapVar.invoke(obj2);
                            }
                        }, ehisVar2.b);
                        final fdap fdapVar2 = new fdap() { // from class: ehik
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdap
                            public final Object invoke(Object obj2) {
                                return ((eheg) ehisVar2.c.b()).c(strA);
                            }
                        };
                        ListenableFuture listenableFutureK2 = eika.k(listenableFutureK, new eooz() { // from class: ehir
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            /* JADX WARN: Type inference failed for: r2v1, types: [com.google.common.util.concurrent.ListenableFuture, java.lang.Object] */
                            @Override // defpackage.eooz
                            public final /* synthetic */ ListenableFuture a(Object obj2) {
                                return fdapVar2.invoke(obj2);
                            }
                        }, eoqg.a);
                        egoc.c(listenableFutureK2, "Failed to register for %s", strA);
                        arrayList2.add(listenableFutureK2);
                    }
                    ListenableFuture listenableFutureB = eika.a(arrayList2).b(new eooy() { // from class: ehip
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.eooy
                        public final ListenableFuture a() {
                            ListenableFuture listenableFutureB2 = ehisVar2.k.f.b();
                            final fdap fdapVar3 = new fdap() { // from class: ehin
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdap
                                public final Object invoke(Object obj2) {
                                    dcgc dcgcVar = (dcgc) obj2;
                                    dcgcVar.getClass();
                                    return Integer.valueOf(Log.w("RegisterInternal", "GMS Core version too old", dcgcVar));
                                }
                            };
                            ListenableFuture listenableFutureE = eika.e(listenableFutureB2, dcgc.class, new ejvr() { // from class: ehio
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ejvr
                                public final Object apply(Object obj2) {
                                    return fdapVar3.invoke(obj2);
                                }
                            }, eoqg.a);
                            egoc.c(listenableFutureE, "Failed to update StorageInfos after registration", new Object[0]);
                            return listenableFutureE;
                        }
                    }, eoqg.a);
                    eieuVarJ.b(listenableFutureB);
                    fczl.a(eieuVarJ, null);
                    return listenableFutureB;
                } finally {
                }
            }
        };
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcsu
    public final /* bridge */ /* synthetic */ Object b() {
        throw null;
    }
}
