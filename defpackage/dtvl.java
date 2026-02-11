package defpackage;

import android.accounts.Account;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.apps.messaging.R;
import com.google.common.util.concurrent.ListenableFuture;
import j$.time.Instant;
import j$.util.Collection;
import j$.util.function.Function$CC;
import j$.util.stream.Stream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dtvl implements dtsl {
    public final Context a;
    public final durk b;
    public final ejwi c;
    public final duku d;
    public final ecev e;
    public final dtpi f;
    public final dutv g;
    public final dutv h;
    public final Executor i;
    public final ejwi j;
    public final ejwi k;
    public final duag m;
    private final List n;
    private final duut o;
    private final dvap p = new dvap();
    public final eooz l = new eooz() { // from class: dtuw
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.eooz
        public final ListenableFuture a(Object obj) {
            return eork.i(dtng.SUCCESS);
        }
    };

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dtvl(Context context, durk durkVar, duku dukuVar, Executor executor, List list, ejwi ejwiVar, ecev ecevVar, ejwi ejwiVar2, ejwi ejwiVar3, dtpi dtpiVar, duut duutVar, duag duagVar) {
        this.a = context;
        this.b = durkVar;
        this.n = list;
        this.c = ejwiVar;
        this.i = executor;
        this.d = dukuVar;
        this.e = ecevVar;
        this.j = ejwiVar2;
        this.k = ejwiVar3;
        this.f = dtpiVar;
        this.o = duutVar;
        this.h = dutv.a(executor);
        this.g = new dutv(executor, new dtvi(ejwiVar3, context));
        this.m = duagVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v10, resolved type: MessageType */
    /* JADX WARN: Multi-variable type inference failed */
    public static dtlw n(String str, long j, long j2, String str2, evqe evqeVar, boolean z, String str3) {
        dtlv dtlvVar = (dtlv) dtlw.a.createBuilder();
        dtlvVar.copyOnWrite();
        dtlw dtlwVar = (dtlw) dtlvVar.instance;
        str.getClass();
        dtlwVar.b |= 1;
        dtlwVar.c = str;
        dtlvVar.copyOnWrite();
        dtlw dtlwVar2 = (dtlw) dtlvVar.instance;
        dtlwVar2.b |= 4;
        dtlwVar2.e = (int) j;
        dtlvVar.copyOnWrite();
        dtlw dtlwVar3 = (dtlw) dtlvVar.instance;
        dtlwVar3.b |= 32;
        dtlwVar3.h = z;
        dtlvVar.copyOnWrite();
        dtlw dtlwVar4 = (dtlw) dtlvVar.instance;
        str3.getClass();
        dtlwVar4.b |= 64;
        dtlwVar4.i = str3;
        if (j2 > 0) {
            dtlvVar.copyOnWrite();
            dtlw dtlwVar5 = (dtlw) dtlvVar.instance;
            dtlwVar5.b |= 8;
            dtlwVar5.f = (int) j2;
        }
        if (j > 2147483647L || j2 > 2147483647L) {
            evsl evslVar = dtmc.b;
            dtmb dtmbVar = (dtmb) dtmc.a.createBuilder();
            dtmbVar.copyOnWrite();
            dtmc dtmcVar = (dtmc) dtmbVar.instance;
            dtmcVar.c |= 1;
            dtmcVar.d = j;
            dtmbVar.copyOnWrite();
            dtmc dtmcVar2 = (dtmc) dtmbVar.instance;
            dtmcVar2.c |= 2;
            dtmcVar2.e = j2;
            dtlvVar.e(evslVar, (dtmc) dtmbVar.build());
        }
        if (str2 != null) {
            dtlvVar.copyOnWrite();
            dtlw dtlwVar6 = (dtlw) dtlvVar.instance;
            dtlwVar6.b |= 2;
            dtlwVar6.d = str2;
        }
        if (evqeVar != null) {
            dtlvVar.copyOnWrite();
            dtlw dtlwVar7 = (dtlw) dtlvVar.instance;
            dtlwVar7.g = evqeVar;
            dtlwVar7.b |= 16;
        }
        return (dtlw) dtlvVar.build();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ejwi o(dtrw dtrwVar, dtqy dtqyVar, dtpi dtpiVar) {
        return dtpiVar.J() ? (dtrwVar.b & 16) != 0 ? ejwi.j(dtrwVar.g) : ejud.a : dtqyVar != null ? ejwi.j(dtqyVar.u) : ejud.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static eoir p(dtma dtmaVar) {
        eoiq eoiqVar = (eoiq) eoir.a.createBuilder();
        String str = dtmaVar.c;
        eoiqVar.copyOnWrite();
        eoir eoirVar = (eoir) eoiqVar.instance;
        str.getClass();
        eoirVar.b |= 1;
        eoirVar.c = str;
        String str2 = dtmaVar.d;
        eoiqVar.copyOnWrite();
        eoir eoirVar2 = (eoir) eoiqVar.instance;
        str2.getClass();
        eoirVar2.b |= 4;
        eoirVar2.e = str2;
        int i = dtmaVar.f;
        eoiqVar.copyOnWrite();
        eoir eoirVar3 = (eoir) eoiqVar.instance;
        eoirVar3.b |= 2;
        eoirVar3.d = i;
        int size = dtmaVar.h.size();
        eoiqVar.copyOnWrite();
        eoir eoirVar4 = (eoir) eoiqVar.instance;
        eoirVar4.b |= 8;
        eoirVar4.f = size;
        String str3 = dtmaVar.j;
        eoiqVar.copyOnWrite();
        eoir eoirVar5 = (eoir) eoiqVar.instance;
        str3.getClass();
        eoirVar5.b |= 128;
        eoirVar5.j = str3;
        long j = dtmaVar.i;
        eoiqVar.copyOnWrite();
        eoir eoirVar6 = (eoir) eoiqVar.instance;
        eoirVar6.b |= 64;
        eoirVar6.i = j;
        return (eoir) eoiqVar.build();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v7, resolved type: MessageType */
    /* JADX WARN: Multi-variable type inference failed */
    public static List s(ecev ecevVar, Uri uri, String str) throws ecgh {
        ArrayList arrayList = new ArrayList();
        for (Uri uri2 : ecevVar.b(uri)) {
            if (ecevVar.i(uri2)) {
                arrayList.addAll(s(ecevVar, uri2, str));
            } else {
                String path = uri2.getPath();
                if (path != null) {
                    long jA = ecevVar.a(uri2);
                    dtlv dtlvVar = (dtlv) dtlw.a.createBuilder();
                    String strReplaceFirst = path.replaceFirst(str, "");
                    dtlvVar.copyOnWrite();
                    dtlw dtlwVar = (dtlw) dtlvVar.instance;
                    strReplaceFirst.getClass();
                    dtlwVar.b |= 1;
                    dtlwVar.c = strReplaceFirst;
                    dtlvVar.copyOnWrite();
                    dtlw dtlwVar2 = (dtlw) dtlvVar.instance;
                    dtlwVar2.b |= 4;
                    dtlwVar2.e = (int) jA;
                    String string = uri2.toString();
                    dtlvVar.copyOnWrite();
                    dtlw dtlwVar3 = (dtlw) dtlvVar.instance;
                    string.getClass();
                    dtlwVar3.b |= 2;
                    dtlwVar3.d = string;
                    if (jA > 2147483647L) {
                        evsl evslVar = dtmc.b;
                        dtmb dtmbVar = (dtmb) dtmc.a.createBuilder();
                        dtmbVar.copyOnWrite();
                        dtmc dtmcVar = (dtmc) dtmbVar.instance;
                        dtmcVar.c |= 1;
                        dtmcVar.d = jA;
                        dtlvVar.e(evslVar, (dtmc) dtmbVar.build());
                    }
                    arrayList.add((dtlw) dtlvVar.build());
                }
            }
        }
        return arrayList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, java.util.Map] */
    public static final ejwi t(ejwi ejwiVar, Map map, String str) {
        ?? r1 = ((ejwt) ejwiVar).a;
        return r1.containsKey(str) ? ejwi.i((dtvt) r1.get(str)) : ejwi.i((dtvt) map.get(str));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ListenableFuture u(final dtqy dtqyVar, ejwi ejwiVar, String str, dtlz dtlzVar, final boolean z, final duku dukuVar, Executor executor, final ecev ecevVar) {
        dvaq dvaqVarG;
        if (dtqyVar == null) {
            return eork.i(null);
        }
        final dtlx dtlxVar = (dtlx) dtma.a.createBuilder();
        String str2 = dtqyVar.d;
        dtlxVar.copyOnWrite();
        dtma dtmaVar = (dtma) dtlxVar.instance;
        str2.getClass();
        dtmaVar.b |= 1;
        dtmaVar.c = str2;
        String str3 = dtqyVar.e;
        dtlxVar.copyOnWrite();
        dtma dtmaVar2 = (dtma) dtlxVar.instance;
        str3.getClass();
        dtmaVar2.b |= 2;
        dtmaVar2.d = str3;
        int i = dtqyVar.f;
        dtlxVar.copyOnWrite();
        dtma dtmaVar3 = (dtma) dtlxVar.instance;
        dtmaVar3.b |= 8;
        dtmaVar3.f = i;
        evqe evqeVar = dtqyVar.g;
        if (evqeVar == null) {
            evqeVar = evqe.a;
        }
        dtlxVar.copyOnWrite();
        dtma dtmaVar4 = (dtma) dtlxVar.instance;
        evqeVar.getClass();
        dtmaVar4.l = evqeVar;
        dtmaVar4.b |= 128;
        long j = dtqyVar.t;
        dtlxVar.copyOnWrite();
        dtma dtmaVar5 = (dtma) dtlxVar.instance;
        dtmaVar5.b |= 32;
        dtmaVar5.i = j;
        dtlxVar.copyOnWrite();
        dtma dtmaVar6 = (dtma) dtlxVar.instance;
        dtmaVar6.g = dtlzVar.e;
        dtmaVar6.b |= 16;
        evtg evtgVar = dtqyVar.v;
        dtlxVar.copyOnWrite();
        dtma dtmaVar7 = (dtma) dtlxVar.instance;
        evtg evtgVar2 = dtmaVar7.k;
        if (!evtgVar2.c()) {
            dtmaVar7.k = evsn.mutableCopy(evtgVar2);
        }
        evpz.addAll(evtgVar, dtmaVar7.k);
        if (ejwiVar.g()) {
            Object objC = ejwiVar.c();
            dtlxVar.copyOnWrite();
            dtma dtmaVar8 = (dtma) dtlxVar.instance;
            dtmaVar8.b |= 64;
            dtmaVar8.j = (String) objC;
        }
        if (str != null) {
            dtlxVar.copyOnWrite();
            dtma dtmaVar9 = (dtma) dtlxVar.instance;
            dtmaVar9.b |= 4;
            dtmaVar9.e = str;
        }
        if ((dtqyVar.b & 32) != 0) {
            evqe evqeVar2 = dtqyVar.h;
            if (evqeVar2 == null) {
                evqeVar2 = evqe.a;
            }
            dtlxVar.copyOnWrite();
            dtma dtmaVar10 = (dtma) dtlxVar.instance;
            evqeVar2.getClass();
            dtmaVar10.m = evqeVar2;
            dtmaVar10.b |= 256;
        }
        final evtg evtgVar3 = dtqyVar.p;
        ListenableFuture listenableFuture = eorv.a;
        if (dtlzVar == dtlz.DOWNLOADED || dtlzVar == dtlz.PENDING_CUSTOM_VALIDATION) {
            if (dtqyVar.o) {
                ejwl.a(true);
                String string = dutx.c(dukuVar.b, dukuVar.m, dtqyVar).toString();
                dtlxVar.copyOnWrite();
                dtma dtmaVar11 = (dtma) dtlxVar.instance;
                string.getClass();
                dtmaVar11.b |= 1024;
                dtmaVar11.n = string;
            }
            dtlz dtlzVar2 = dtlz.PENDING_CUSTOM_VALIDATION;
            durt.c("%s: getDataFileUris %s", "MDDManager", dtqyVar.d);
            final boolean z2 = dtlzVar != dtlzVar2 && dutx.j(dtqyVar);
            ekgi ekgiVar = new ekgi();
            if (z2) {
                ekgiVar.g(dukuVar.d.b(dtqyVar));
            }
            final ekgp ekgpVarB = ekgiVar.b();
            dvaq dvaqVarE = dvaq.e(dukuVar.h());
            eooz eoozVar = new eooz() { // from class: dukt
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.eooz
                public final ListenableFuture a(Object obj) {
                    if (z2 && !z) {
                        return eork.i(ekoj.a);
                    }
                    return dukuVar.d.k(dtqyVar);
                }
            };
            Executor executor2 = dukuVar.n;
            dvaqVarG = dvaq.e(dvaqVarE.g(eoozVar, executor2).f(new ejvr() { // from class: duix
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejvr
                public final Object apply(Object obj) {
                    ekgp ekgpVar = (ekgp) obj;
                    if (!z2) {
                        return ekgpVar;
                    }
                    ekgp ekgpVar2 = ekgpVarB;
                    return !z ? ekgpVar2 : dukuVar.d.c(ekgpVar2, ekgpVar);
                }
            }, executor2).f(new ejvr() { // from class: duiy
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejvr
                public final Object apply(Object obj) {
                    ekgi ekgiVar2 = new ekgi();
                    ekqg ekqgVarListIterator = ((ekgp) obj).entrySet().listIterator();
                    while (ekqgVarListIterator.hasNext()) {
                        Map.Entry entry = (Map.Entry) ekqgVarListIterator.next();
                        dtqs dtqsVar = (dtqs) entry.getKey();
                        if (entry.getValue() != null) {
                            if ((dtqsVar.b & 256) != 0) {
                                Uri uriBuild = (Uri) entry.getValue();
                                exyx exyxVar = dtqsVar.k;
                                if (exyxVar == null) {
                                    exyxVar = exyx.a;
                                }
                                if (dukuVar.p.C() && exyxVar.b.size() != 0) {
                                    uriBuild = uriBuild.buildUpon().encodedFragment(echy.a(exyxVar)).build();
                                }
                                ekgiVar2.i(dtqsVar, uriBuild);
                            } else {
                                ekgiVar2.j(entry);
                            }
                        }
                    }
                    return ekgiVar2.b();
                }
            }, executor2)).g(new eooz() { // from class: dtur
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.eooz
                public final ListenableFuture a(Object obj) {
                    boolean zG;
                    dtlx dtlxVar2;
                    evqe evqeVar3;
                    ecev ecevVar2 = ecevVar;
                    ekgp ekgpVar = (ekgp) obj;
                    for (dtqs dtqsVar : evtgVar3) {
                        if (!ekgpVar.containsKey(dtqsVar)) {
                            dtov dtovVarA = dtox.a();
                            dtovVarA.a = dtow.DOWNLOADED_FILE_NOT_FOUND_ERROR;
                            dtovVarA.b = "getDataFileUris() resolved to null";
                            return eork.h(dtovVarA.a());
                        }
                        Uri uri = (Uri) ekgpVar.get(dtqsVar);
                        try {
                            zG = dutx.g(dtqsVar);
                            dtlxVar2 = dtlxVar;
                        } catch (IOException e) {
                            durt.j(e, "Failed to list files under directory:".concat(String.valueOf(String.valueOf(uri))));
                        }
                        if (zG && ecevVar2.i(uri)) {
                            String path = uri.getPath();
                            if (path != null) {
                                List listS = dtvl.s(ecevVar2, uri, path);
                                dtlxVar2.copyOnWrite();
                                dtma dtmaVar12 = (dtma) dtlxVar2.instance;
                                dtma dtmaVar13 = dtma.a;
                                dtmaVar12.a();
                                evpz.addAll(listS, dtmaVar12.h);
                            }
                        } else {
                            String str4 = dtqsVar.c;
                            long j2 = dtqsVar.e;
                            long j3 = dtqsVar.j;
                            String string2 = uri.toString();
                            if ((dtqsVar.b & 8192) != 0) {
                                evqeVar3 = dtqsVar.q;
                                if (evqeVar3 == null) {
                                    evqeVar3 = evqe.a;
                                }
                            } else {
                                evqeVar3 = null;
                            }
                            dtlxVar2.a(dtvl.n(str4, j2, j3, string2, evqeVar3, true, dtqsVar.g));
                        }
                    }
                    return eorv.a;
                }
            }, executor);
        } else {
            final dugr dugrVar = dukuVar.d;
            dvaq dvaqVarE2 = dvaq.e(eork.i(dtqyVar.p));
            ejvr ejvrVar = new ejvr() { // from class: duey
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejvr
                public final Object apply(Object obj) {
                    Stream stream = Collection.EL.stream((List) obj);
                    Function function = new Function() { // from class: dubj
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function2) {
                            return Function$CC.$default$andThen(this, function2);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj2) {
                            return (dtqs) obj2;
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function2) {
                            return Function$CC.$default$compose(this, function2);
                        }
                    };
                    final dtqy dtqyVar2 = dtqyVar;
                    return (ekgp) stream.collect(ekcv.a(function, new Function() { // from class: dubk
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function2) {
                            return Function$CC.$default$andThen(this, function2);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj2) {
                            dtqs dtqsVar = (dtqs) obj2;
                            int iA = dtqw.a(dtqyVar2.k);
                            if (iA == 0) {
                                iA = 1;
                            }
                            return duob.a(dtqsVar, iA);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function2) {
                            return Function$CC.$default$compose(this, function2);
                        }
                    }));
                }
            };
            Executor executor3 = dugrVar.h;
            final dvaq dvaqVarF = dvaqVarE2.f(ejvrVar, executor3);
            dvaqVarG = dvaq.e(dvaqVarF.g(new eooz() { // from class: dufa
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.eooz
                public final ListenableFuture a(Object obj) {
                    return dugrVar.e.c.f(ekhx.o(((ekgp) obj).values()));
                }
            }, executor3).g(new eooz() { // from class: dufb
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.eooz
                public final ListenableFuture a(Object obj) {
                    ekgp ekgpVar = (ekgp) obj;
                    ekgp ekgpVar2 = (ekgp) eork.q(dvaqVarF);
                    HashMap map = new HashMap();
                    ekqg ekqgVarListIterator = ekgpVar2.entrySet().listIterator();
                    while (ekqgVarListIterator.hasNext()) {
                        Map.Entry entry = (Map.Entry) ekqgVarListIterator.next();
                        if (ekgpVar.containsKey(entry.getValue())) {
                            dtqs dtqsVar = (dtqs) entry.getKey();
                            dtru dtruVarB = dtru.b(((dtsh) ekgpVar.get(entry.getValue())).d);
                            if (dtruVarB == null) {
                                dtruVarB = dtru.NONE;
                            }
                            map.put(dtqsVar, dtruVarB);
                        }
                    }
                    return eork.i(ekgp.j(map));
                }
            }, executor3)).g(new eooz() { // from class: dtus
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.eooz
                public final ListenableFuture a(Object obj) {
                    evqe evqeVar3;
                    ekgp ekgpVar = (ekgp) obj;
                    for (dtqs dtqsVar : evtgVar3) {
                        String str4 = dtqsVar.c;
                        long j2 = dtqsVar.e;
                        long j3 = dtqsVar.j;
                        if ((dtqsVar.b & 8192) != 0) {
                            evqeVar3 = dtqsVar.q;
                            if (evqeVar3 == null) {
                                evqeVar3 = evqe.a;
                            }
                        } else {
                            evqeVar3 = null;
                        }
                        evqe evqeVar4 = evqeVar3;
                        boolean z3 = false;
                        if (ekgpVar.containsKey(dtqsVar) && ekgpVar.get(dtqsVar) == dtru.DOWNLOAD_COMPLETE) {
                            z3 = true;
                        }
                        dtlxVar.a(dtvl.n(str4, j2, j3, null, evqeVar4, z3, dtqsVar.g));
                    }
                    return eorv.a;
                }
            }, executor);
        }
        return dvaq.e(dvaqVarG).f(new ejvr() { // from class: dtut
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                return (dtma) dtlxVar.build();
            }
        }, executor).c(dtox.class, new ejvr() { // from class: dtuu
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                return null;
            }
        }, executor);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final ListenableFuture w(final boolean z) {
        dvaq dvaqVarE = dvaq.e(r());
        eooz eoozVar = new eooz() { // from class: dtst
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                dtvl dtvlVar = this.a;
                return dtvlVar.d.d(z, dtvlVar.l);
            }
        };
        Executor executor = this.i;
        return dvaqVarE.g(eoozVar, executor).g(new eooz() { // from class: dtsu
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                return this.a.r();
            }
        }, executor).g(new eooz() { // from class: dtsv
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                dtvl dtvlVar = this.a;
                return dtvlVar.d.d(z, dtvlVar.l);
            }
        }, executor);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void x(final int i, final ListenableFuture listenableFuture, final long j, final eoir eoirVar, final dtvk dtvkVar, final dtvj dtvjVar) {
        listenableFuture.b(eiid.k(new Runnable() { // from class: dtss
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                final dtvl dtvlVar = this.a;
                final long jB = dtvlVar.m.b() - j;
                final eoir eoirVar2 = eoirVar;
                final ListenableFuture listenableFuture2 = listenableFuture;
                final dtvj dtvjVar2 = dtvjVar;
                final dtvk dtvkVar2 = dtvkVar;
                final int i2 = i;
                eika.g(new Runnable() { // from class: dtto
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    /* JADX WARN: Removed duplicated region for block: B:37:0x004d  */
                    /* JADX WARN: Removed duplicated region for block: B:40:0x00b1  */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void run() {
                        Object objQ;
                        int iA;
                        evtg evtgVar;
                        ListenableFuture listenableFuture3 = listenableFuture2;
                        dtvj dtvjVar3 = dtvjVar2;
                        try {
                            objQ = eork.q(listenableFuture3);
                        } catch (Throwable th) {
                            th = th;
                            objQ = null;
                        }
                        try {
                            iA = dtvjVar3.a(objQ);
                        } catch (Throwable th2) {
                            th = th2;
                            if (th instanceof ExecutionException) {
                                th = th.getCause();
                            }
                            iA = th instanceof CancellationException ? 5 : th instanceof InterruptedException ? 6 : th instanceof IOException ? 7 : th instanceof IllegalStateException ? 8 : th instanceof IllegalArgumentException ? 9 : th instanceof UnsupportedOperationException ? 10 : th instanceof dtox ? 11 : 4;
                            eoir eoirVar3 = eoirVar2;
                            if (objQ != null) {
                            }
                            int i3 = i2;
                            eojk eojkVar = (eojk) eojl.a.createBuilder();
                            eojkVar.copyOnWrite();
                            eojl eojlVar = (eojl) eojkVar.instance;
                            eojlVar.c = i3 - 2;
                            eojlVar.b |= 1;
                            eojkVar.copyOnWrite();
                            eojl eojlVar2 = (eojl) eojkVar.instance;
                            long j2 = jB;
                            eojlVar2.d = iA - 2;
                            eojlVar2.b |= 2;
                            eojkVar.copyOnWrite();
                            eojl eojlVar3 = (eojl) eojkVar.instance;
                            eojlVar3.b |= 4;
                            eojlVar3.f = j2;
                            eojkVar.copyOnWrite();
                            eojl eojlVar4 = (eojl) eojkVar.instance;
                            eoirVar3.getClass();
                            evtgVar = eojlVar4.e;
                            if (!evtgVar.c()) {
                            }
                            dtvl dtvlVar2 = dtvlVar;
                            eojlVar4.e.add(eoirVar3);
                            dtvlVar2.b.g((eojl) eojkVar.build());
                        }
                        eoir eoirVar32 = eoirVar2;
                        if (objQ != null) {
                            dtvk dtvkVar3 = dtvkVar2;
                            eoiq eoiqVar = (eoiq) eoirVar32.toBuilder();
                            eoiqVar.mergeFrom((eoiq) dtvkVar3.a(objQ));
                            eoirVar32 = (eoir) eoiqVar.build();
                        }
                        int i32 = i2;
                        eojk eojkVar2 = (eojk) eojl.a.createBuilder();
                        eojkVar2.copyOnWrite();
                        eojl eojlVar5 = (eojl) eojkVar2.instance;
                        eojlVar5.c = i32 - 2;
                        eojlVar5.b |= 1;
                        eojkVar2.copyOnWrite();
                        eojl eojlVar22 = (eojl) eojkVar2.instance;
                        long j22 = jB;
                        eojlVar22.d = iA - 2;
                        eojlVar22.b |= 2;
                        eojkVar2.copyOnWrite();
                        eojl eojlVar32 = (eojl) eojkVar2.instance;
                        eojlVar32.b |= 4;
                        eojlVar32.f = j22;
                        eojkVar2.copyOnWrite();
                        eojl eojlVar42 = (eojl) eojkVar2.instance;
                        eoirVar32.getClass();
                        evtgVar = eojlVar42.e;
                        if (!evtgVar.c()) {
                            eojlVar42.e = evsn.mutableCopy(evtgVar);
                        }
                        dtvl dtvlVar22 = dtvlVar;
                        eojlVar42.e.add(eoirVar32);
                        dtvlVar22.b.g((eojl) eojkVar2.build());
                    }
                }, dtvlVar.i);
            }
        }), eoqg.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dtsl
    public final ListenableFuture a(final dtmh dtmhVar) {
        long jB = this.m.b();
        ListenableFuture listenableFutureB = this.p.b(new eooy() { // from class: dtuo
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooy
            public final ListenableFuture a() {
                dtmk dtmkVar = (dtmk) dtmhVar;
                dtns dtnsVar = dtmkVar.a;
                String str = dtnsVar.c;
                String str2 = dtnsVar.i;
                Long lValueOf = Long.valueOf(dtnsVar.h);
                ejwi ejwiVar = dtmkVar.b;
                String strValueOf = String.valueOf(ejwiVar.f());
                ejwi ejwiVar2 = dtmkVar.c;
                durt.d("%s: Adding for download group = '%s', variant = '%s', buildId = '%d' and associating it with account = '%s', variant = '%s'", "MobileDataDownload", str, str2, lValueOf, strValueOf, String.valueOf(ejwiVar2.f()));
                dtvl dtvlVar = this.a;
                if (dtvlVar.f.J() && ejwiVar2.g() && !dtnsVar.i.equals(ejwiVar2.c())) {
                    durt.i("%s: Added group = '%s' with wrong variant id: '%s' v.s. '%s' ", "MobileDataDownload", dtnsVar.c, ejwiVar2.c(), dtnsVar.i);
                    return eork.i(false);
                }
                if ((dtnsVar.b & 2) == 0) {
                    dtnr dtnrVar = (dtnr) dtnsVar.toBuilder();
                    String packageName = dtvlVar.a.getPackageName();
                    dtnrVar.copyOnWrite();
                    dtns dtnsVar2 = (dtns) dtnrVar.instance;
                    packageName.getClass();
                    dtnsVar2.b |= 2;
                    dtnsVar2.d = packageName;
                    dtnsVar = (dtns) dtnrVar.build();
                } else if (!dtvlVar.a.getPackageName().equals(dtnsVar.d)) {
                    durt.i("%s: Added group = '%s' with wrong owner package: '%s' v.s. '%s' ", "MobileDataDownload", dtnsVar.c, dtvlVar.a.getPackageName(), dtnsVar.d);
                    return eork.i(false);
                }
                dtrv dtrvVar = (dtrv) dtrw.a.createBuilder();
                String str3 = dtnsVar.c;
                dtrvVar.copyOnWrite();
                dtrw dtrwVar = (dtrw) dtrvVar.instance;
                str3.getClass();
                dtrwVar.b |= 1;
                dtrwVar.c = str3;
                String str4 = dtnsVar.d;
                dtrvVar.copyOnWrite();
                dtrw dtrwVar2 = (dtrw) dtrvVar.instance;
                str4.getClass();
                dtrwVar2.b = 2 | dtrwVar2.b;
                dtrwVar2.d = str4;
                if (ejwiVar.g()) {
                    String strA = dtvy.a((Account) ejwiVar.c());
                    dtrvVar.copyOnWrite();
                    dtrw dtrwVar3 = (dtrw) dtrvVar.instance;
                    dtrwVar3.b = 4 | dtrwVar3.b;
                    dtrwVar3.e = strA;
                }
                if (ejwiVar2.g()) {
                    Object objC = ejwiVar2.c();
                    dtrvVar.copyOnWrite();
                    dtrw dtrwVar4 = (dtrw) dtrvVar.instance;
                    dtrwVar4.b |= 16;
                    dtrwVar4.g = (String) objC;
                }
                try {
                    byte[] byteArray = dtnsVar.toByteArray();
                    evrr evrrVar = evrr.a;
                    evuq evuqVar = evuq.a;
                    final dtqy dtqyVar = (dtqy) evsn.parseFrom(dtqy.a, byteArray, evrr.a);
                    Stream map = Collection.EL.stream(dtnsVar.g).map(new Function() { // from class: duua
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            dtnq dtnqVar = (dtnq) obj;
                            for (dtqs dtqsVar : dtqyVar.p) {
                                if (dtqsVar.c.equals(dtnqVar.c)) {
                                    evsl evslVar = dtos.b;
                                    evsl evslVarCheckIsLite = evsn.checkIsLite(evslVar);
                                    dtnqVar.d(evslVarCheckIsLite);
                                    if (!dtnqVar.r.o(evslVarCheckIsLite.d)) {
                                        return dtqsVar;
                                    }
                                    evsl evslVarCheckIsLite2 = evsn.checkIsLite(evslVar);
                                    dtnqVar.d(evslVarCheckIsLite2);
                                    Object objL = dtnqVar.r.l(evslVarCheckIsLite2.d);
                                    dtos dtosVar = (dtos) (objL == null ? evslVarCheckIsLite2.b : evslVarCheckIsLite2.c(objL));
                                    dtqp dtqpVar = (dtqp) dtqsVar.toBuilder();
                                    long j = dtosVar.d;
                                    dtqpVar.copyOnWrite();
                                    dtqs dtqsVar2 = (dtqs) dtqpVar.instance;
                                    dtqsVar2.b |= 4;
                                    dtqsVar2.e = j;
                                    long j2 = dtosVar.e;
                                    dtqpVar.copyOnWrite();
                                    dtqs dtqsVar3 = (dtqs) dtqpVar.instance;
                                    dtqsVar3.b |= 128;
                                    dtqsVar3.j = j2;
                                    return (dtqs) dtqpVar.build();
                                }
                            }
                            throw new IllegalArgumentException("DataFileGroupInternal does not contain DataFile with fileId: ".concat(String.valueOf(dtnqVar.c)));
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    });
                    int i = ekgb.d;
                    ekgb ekgbVar = (ekgb) map.collect(ekcv.a);
                    dtqx dtqxVar = (dtqx) dtqyVar.toBuilder();
                    dtqxVar.copyOnWrite();
                    ((dtqy) dtqxVar.instance).p = dtqy.emptyProtobufList();
                    dtqxVar.a(ekgbVar);
                    final dtqy dtqyVar2 = (dtqy) dtqxVar.build();
                    final duku dukuVar = dtvlVar.d;
                    final dtrw dtrwVar5 = (dtrw) dtrvVar.build();
                    final eooz eoozVar = dtvlVar.l;
                    durt.c("%s addGroupForDownload %s", "MDDManager", dtrwVar5.c);
                    return eika.f(eika.k(dukuVar.h(), new eooz() { // from class: dukn
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        /* JADX DEBUG: Multi-variable search result rejected for r10v7, resolved type: E */
                        /* JADX DEBUG: Multi-variable search result rejected for r11v1, resolved type: E */
                        /* JADX DEBUG: Multi-variable search result rejected for r13v27, resolved type: E */
                        /* JADX DEBUG: Multi-variable search result rejected for r20v16, resolved type: boolean */
                        /* JADX DEBUG: Multi-variable search result rejected for r20v17, resolved type: boolean */
                        /* JADX DEBUG: Multi-variable search result rejected for r20v18, resolved type: boolean */
                        /* JADX DEBUG: Multi-variable search result rejected for r20v19, resolved type: boolean */
                        /* JADX DEBUG: Multi-variable search result rejected for r20v20, resolved type: boolean */
                        /* JADX DEBUG: Multi-variable search result rejected for r20v21, resolved type: boolean */
                        /* JADX DEBUG: Multi-variable search result rejected for r20v6, resolved type: boolean */
                        /* JADX DEBUG: Multi-variable search result rejected for r20v7, resolved type: boolean */
                        /* JADX DEBUG: Multi-variable search result rejected for r3v2, resolved type: E */
                        /* JADX WARN: Code restructure failed: missing block: B:141:0x020c, code lost:
                        
                            r2 = r10.c;
                            r3 = r8.c;
                            r4 = new java.lang.Object[4];
                            r4[r20 == true ? 1 : 0] = "DataFileGroupValidator";
                            r4[1] = r12;
                            r4[2] = r2;
                            r4[r24] = r3;
                            defpackage.durt.i("%s Delta File of Datafile details missing in added group = %s, file id = %s, delta file UrlToDownload = %s.", r4);
                            r20 = r20;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:148:0x0256, code lost:
                        
                            r20 = r8;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:149:0x0259, code lost:
                        
                            r20 = r8;
                            r24 = 3;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:150:0x025d, code lost:
                        
                            r2 = r0.d;
                            r3 = r10.c;
                            r4 = new java.lang.Object[r24];
                            r4[r20 == true ? 1 : 0] = "DataFileGroupValidator";
                            r4[1] = r2;
                            r4[2] = r3;
                            defpackage.durt.i("%s File details missing in added group = %s, file id = %s", r4);
                            r20 = r20;
                         */
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Removed duplicated region for block: B:176:0x02ef  */
                        /* JADX WARN: Removed duplicated region for block: B:90:0x015c  */
                        /* JADX WARN: Removed duplicated region for block: B:99:0x017a  */
                        @Override // defpackage.eooz
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final ListenableFuture a(Object obj) throws duok, NoSuchAlgorithmException, dubg {
                            int iA;
                            int i2;
                            int i3;
                            int iA2;
                            boolean z;
                            dtqy dtqyVar3 = dtqyVar2;
                            boolean zIsEmpty = dtqyVar3.d.isEmpty();
                            final duku dukuVar2 = dukuVar;
                            final eooz eoozVar2 = eoozVar;
                            int i4 = 0;
                            if (zIsEmpty) {
                                durt.g("%s Group name missing in added group", "DataFileGroupValidator");
                            } else if (dtqyVar3.d.contains("|")) {
                                durt.h("%s Group name = %s contains '|'", "DataFileGroupValidator", dtqyVar3.d);
                            } else {
                                if (!dtqyVar3.e.contains("|")) {
                                    Iterator it = dtqyVar3.p.iterator();
                                    loop0: while (true) {
                                        if (it.hasNext()) {
                                            dtqs dtqsVar = (dtqs) it.next();
                                            if (!dtqsVar.c.isEmpty() && !dtqsVar.c.contains("|")) {
                                                int i5 = (!dutx.g(dtqsVar) ? !((dtqsVar.b & 16) == 0 || dtqsVar.g.isEmpty()) : !((dtqsVar.b & 64) == 0 || dtqsVar.i.isEmpty())) ? i4 : 1;
                                                int iA3 = dtqr.a(dtqsVar.f);
                                                if (iA3 == 0) {
                                                    iA3 = 1;
                                                }
                                                int i6 = ((dutx.g(dtqsVar) && i5 == 0) ? 1 : i4) | (iA3 + (-1) != 0 ? i5 ^ 1 : i5);
                                                int iA4 = dtqm.a(dtqsVar.n);
                                                if (iA4 != 0 && iA4 == 2 && dtqsVar.o.isEmpty()) {
                                                    i3 = i4;
                                                    i2 = 3;
                                                } else {
                                                    i2 = 3;
                                                    i3 = 1;
                                                }
                                                if (dtqsVar.d.isEmpty() || dtqsVar.d.contains("|") || dtqsVar.e < 0 || i6 == 0 || i3 == 0 || dutx.e(dtqsVar).contains("|")) {
                                                    break;
                                                }
                                                dtpi dtpiVar = dukuVar2.p;
                                                if ((dtqsVar.b & 32) != 0) {
                                                    exyx exyxVar = dtqsVar.h;
                                                    if (exyxVar == null) {
                                                        exyxVar = exyx.a;
                                                    }
                                                    if (!duah.a(exyxVar)) {
                                                        break;
                                                    }
                                                    String str5 = dtqyVar3.d;
                                                    if (dutx.g(dtqsVar)) {
                                                        if (!dtpiVar.M()) {
                                                            durt.h("Feature enableZipFolder is not enabled. Group = %s, file id = %s", str5, dtqsVar.c);
                                                            break;
                                                        }
                                                        exyx exyxVar2 = dtqsVar.h;
                                                        if (exyxVar2 == null) {
                                                            exyxVar2 = exyx.a;
                                                        }
                                                        if (exyxVar2.b.size() > 1) {
                                                            durt.h("Download zip folder transform cannot not be applied with other transforms. Group = %s, file id = %s", str5, dtqsVar.c);
                                                            break;
                                                        }
                                                        exyx exyxVar3 = dtqsVar.h;
                                                        if (exyxVar3 == null) {
                                                            exyxVar3 = exyx.a;
                                                        }
                                                        exyv exyvVar = (exyv) exyxVar3.b.get(i4);
                                                        if (!"*".equals((exyvVar.b == 4 ? (exyz) exyvVar.c : exyz.a).c)) {
                                                            durt.h("Download zip folder transform can only have * as target. Group = %s, file id = %s", str5, dtqsVar.c);
                                                            break;
                                                        }
                                                    } else {
                                                        int iA5 = dtqr.a(dtqsVar.f);
                                                        if ((iA5 == 0 || iA5 != 2) && (dtqsVar.b & 64) == 0) {
                                                            durt.h("Download checksum must be provided. Group = %s, file id = %s", dtqyVar3.d, dtqsVar.c);
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    if ((dtqsVar.b & 256) != 0) {
                                                        exyx exyxVar4 = dtqsVar.k;
                                                        if (exyxVar4 == null) {
                                                            exyxVar4 = exyx.a;
                                                        }
                                                        if (!duah.a(exyxVar4)) {
                                                            break;
                                                        }
                                                    }
                                                    String str6 = dtqyVar3.d;
                                                    for (dtrc dtrcVar : dtqsVar.l) {
                                                        int i7 = i4;
                                                        if (!dtrcVar.c.isEmpty() && !dtrcVar.c.contains("|") && (dtrcVar.b & 2) != 0 && dtrcVar.d >= 0 && !dtrcVar.e.isEmpty() && !dtrcVar.e.contains("|")) {
                                                            int i8 = dtrcVar.b;
                                                            if ((i8 & 8) != 0 && (iA2 = dtrb.a(dtrcVar.f)) != 0) {
                                                                Iterator it2 = it;
                                                                if (iA2 != 1 && (i8 & 16) != 0) {
                                                                    dtqk dtqkVar = dtrcVar.g;
                                                                    if (dtqkVar == null) {
                                                                        dtqkVar = dtqk.a;
                                                                    }
                                                                    if (dtqkVar.c.isEmpty()) {
                                                                        break loop0;
                                                                    }
                                                                    dtqk dtqkVar2 = dtrcVar.g;
                                                                    if (dtqkVar2 == null) {
                                                                        dtqkVar2 = dtqk.a;
                                                                    }
                                                                    if (dtqkVar2.c.contains("|")) {
                                                                        break loop0;
                                                                    }
                                                                    i4 = i7 == true ? 1 : 0;
                                                                    it = it2;
                                                                } else {
                                                                    break loop0;
                                                                }
                                                            } else {
                                                                break loop0;
                                                            }
                                                        } else {
                                                            break loop0;
                                                        }
                                                    }
                                                    Iterator it3 = it;
                                                    int i9 = i4;
                                                    if (dutx.k(dtqsVar) && !dtpiVar.L()) {
                                                        String str7 = dtqyVar3.d;
                                                        String str8 = dtqsVar.c;
                                                        String str9 = dtqsVar.d;
                                                        Object[] objArr = new Object[4];
                                                        objArr[i9 == true ? 1 : 0] = "DataFileGroupValidator";
                                                        objArr[1] = str7;
                                                        objArr[2] = str8;
                                                        objArr[i2] = str9;
                                                        durt.i("%s File detected as sideloaded, but sideloading is not enabled. group = %s, file id = %s, file url = %s", objArr);
                                                        z = i9;
                                                        break;
                                                    }
                                                    i4 = i9 == true ? 1 : 0;
                                                    it = it3;
                                                }
                                            } else {
                                                break;
                                            }
                                        } else {
                                            int i10 = i4;
                                            int i11 = i10 == true ? 1 : 0;
                                            loop2: while (true) {
                                                if (i11 < dtqyVar3.p.size()) {
                                                    int i12 = i11 + 1;
                                                    for (int i13 = i12; i13 < dtqyVar3.p.size(); i13++) {
                                                        if (((dtqs) dtqyVar3.p.get(i11)).c.equals(((dtqs) dtqyVar3.p.get(i13)).c)) {
                                                            String str10 = dtqyVar3.d;
                                                            String str11 = ((dtqs) dtqyVar3.p.get(i11)).c;
                                                            Object[] objArr2 = new Object[3];
                                                            objArr2[i10 == true ? 1 : 0] = "DataFileGroupValidator";
                                                            objArr2[1] = str10;
                                                            objArr2[2] = str11;
                                                            durt.i("%s Repeated file id in added group = %s, file id = %s", objArr2);
                                                            z = i10;
                                                            break loop2;
                                                        }
                                                    }
                                                    i11 = i12;
                                                } else {
                                                    dtrk dtrkVar = dtqyVar3.n;
                                                    if (dtrkVar == null) {
                                                        dtrkVar = dtrk.a;
                                                    }
                                                    int iA6 = dtrh.a(dtrkVar.d);
                                                    if (iA6 != 0 && iA6 == 3) {
                                                        dtrk dtrkVar2 = dtqyVar3.n;
                                                        if (dtrkVar2 == null) {
                                                            dtrkVar2 = dtrk.a;
                                                        }
                                                        if (dtrkVar2.e <= 0) {
                                                            durt.g("%s For DOWNLOAD_FIRST_ON_WIFI_THEN_ON_ANY_NETWORK policy, the download_first_on_wifi_period_secs must be > 0", "DataFileGroupValidator");
                                                            z = i10;
                                                        } else {
                                                            if (duiv.c(dukuVar2.b) || (iA = dtqw.a(dtqyVar3.k)) == 0 || iA != 3) {
                                                                ekgb ekgbVarA = duku.a(dtqyVar3.p);
                                                                dtqx dtqxVar2 = (dtqx) dtqyVar3.toBuilder();
                                                                dtqxVar2.copyOnWrite();
                                                                ((dtqy) dtqxVar2.instance).p = dtqy.emptyProtobufList();
                                                                dtqxVar2.a(ekgbVarA);
                                                                final dtqy dtqyVar4 = (dtqy) dtqxVar2.build();
                                                                try {
                                                                    final dugr dugrVar = dukuVar2.d;
                                                                    boolean zL = dutx.l(dutx.a(dtqyVar4), dugrVar.m);
                                                                    final dtrw dtrwVar6 = dtrwVar5;
                                                                    if (zL) {
                                                                        durt.h("%s: Trying to add expired group %s.", "FileGroupManager", dtrwVar6.c);
                                                                        dugr.C(1048, dugrVar.b, dtqyVar4);
                                                                        throw new dubg();
                                                                    }
                                                                    if (!dugrVar.v(dtrwVar6.d)) {
                                                                        String str12 = dtrwVar6.c;
                                                                        String str13 = dtrwVar6.d;
                                                                        Object[] objArr3 = new Object[3];
                                                                        objArr3[i10 == true ? 1 : 0] = "FileGroupManager";
                                                                        objArr3[1] = str12;
                                                                        objArr3[2] = str13;
                                                                        durt.i("%s: Trying to add group %s for uninstalled app %s.", objArr3);
                                                                        dugr.C(1042, dugrVar.b, dtqyVar4);
                                                                        throw new duok();
                                                                    }
                                                                    ListenableFuture listenableFutureI = eork.i(null);
                                                                    if (dugrVar.k.E()) {
                                                                        dtrk dtrkVar3 = dtqyVar4.n;
                                                                        if (dtrkVar3 == null) {
                                                                            dtrkVar3 = dtrk.a;
                                                                        }
                                                                        int iA7 = dtre.a(dtrkVar3.f);
                                                                        if (iA7 != 0 && iA7 == 2) {
                                                                            listenableFutureI = dugrVar.r(dugrVar.d.h(dtrwVar6), new eooz() { // from class: duen
                                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                @Override // defpackage.eooz
                                                                                public final ListenableFuture a(Object obj2) throws duaf {
                                                                                    dtry dtryVar = (dtry) obj2;
                                                                                    if (dtryVar == null) {
                                                                                        dtryVar = dtry.a;
                                                                                    }
                                                                                    if (dtryVar.b) {
                                                                                        return eork.i(null);
                                                                                    }
                                                                                    dtqy dtqyVar5 = dtqyVar4;
                                                                                    dtrw dtrwVar7 = dtrwVar6;
                                                                                    dugr dugrVar2 = dugrVar;
                                                                                    durt.d("%s: Trying to add group %s that requires activation %s.", "FileGroupManager", dtrwVar7.c, dtrwVar7.d);
                                                                                    dugr.C(1055, dugrVar2.b, dtqyVar5);
                                                                                    throw new duaf();
                                                                                }
                                                                            });
                                                                        }
                                                                    }
                                                                    dvaq dvaqVarE = dvaq.e(listenableFutureI);
                                                                    eooz eoozVar3 = new eooz() { // from class: dueo
                                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                        @Override // defpackage.eooz
                                                                        public final ListenableFuture a(Object obj2) {
                                                                            final dtrw dtrwVar7 = dtrwVar6;
                                                                            dtrv dtrvVar2 = (dtrv) dtrwVar7.toBuilder();
                                                                            dtrvVar2.copyOnWrite();
                                                                            dtrw dtrwVar8 = (dtrw) dtrvVar2.instance;
                                                                            dtrwVar8.b |= 8;
                                                                            dtrwVar8.f = false;
                                                                            dtrw dtrwVar9 = (dtrw) dtrvVar2.build();
                                                                            final dugr dugrVar2 = dugrVar;
                                                                            ListenableFuture listenableFutureG = dugrVar2.d.g(dtrwVar9);
                                                                            final dtqy dtqyVar5 = dtqyVar4;
                                                                            return dugrVar2.r(listenableFutureG, new eooz() { // from class: duej
                                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                @Override // defpackage.eooz
                                                                                public final ListenableFuture a(Object obj3) {
                                                                                    final dtqy dtqyVar6 = dtqyVar5;
                                                                                    dtqy dtqyVar7 = (dtqy) obj3;
                                                                                    if (dtqyVar7 != null) {
                                                                                        return eork.i(dugr.a(dtqyVar6, dtqyVar7));
                                                                                    }
                                                                                    dtrw dtrwVar10 = dtrwVar7;
                                                                                    dugr dugrVar3 = dugrVar2;
                                                                                    dtrv dtrvVar3 = (dtrv) dtrwVar10.toBuilder();
                                                                                    dtrvVar3.copyOnWrite();
                                                                                    dtrw dtrwVar11 = (dtrw) dtrvVar3.instance;
                                                                                    dtrwVar11.b |= 8;
                                                                                    dtrwVar11.f = true;
                                                                                    return dugrVar3.r(dugrVar3.d.g((dtrw) dtrvVar3.build()), new eooz() { // from class: ducw
                                                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                        @Override // defpackage.eooz
                                                                                        public final ListenableFuture a(Object obj4) {
                                                                                            dtqy dtqyVar8 = (dtqy) obj4;
                                                                                            return eork.i(dtqyVar8 == null ? ejwi.j(eokz.GROUP_NOT_FOUND) : dugr.a(dtqyVar6, dtqyVar8));
                                                                                        }
                                                                                    });
                                                                                }
                                                                            });
                                                                        }
                                                                    };
                                                                    Executor executor = dugrVar.h;
                                                                    dvaq dvaqVarE2 = dvaq.e(dvaqVarE.g(eoozVar3, executor).g(new eooz() { // from class: dueq
                                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                        @Override // defpackage.eooz
                                                                        public final ListenableFuture a(Object obj2) {
                                                                            final ejwi ejwiVar3 = (ejwi) obj2;
                                                                            boolean zG = ejwiVar3.g();
                                                                            final dtrw dtrwVar7 = dtrwVar6;
                                                                            if (!zG) {
                                                                                durt.c("%s: Received duplicate config for group: %s", "FileGroupManager", dtrwVar7.c);
                                                                                return eork.i(false);
                                                                            }
                                                                            final dtqy dtqyVar5 = dtqyVar4;
                                                                            if (dutx.j(dtqyVar5)) {
                                                                                int i14 = elcz.a;
                                                                                elcv elcvVarF = elcx.a.f();
                                                                                elcvVarF.l(dtqyVar5.u);
                                                                                elcvVarF.l("|");
                                                                                elcvVarF.l(dtrwVar7.e);
                                                                                elcvVarF.l("|");
                                                                                elcvVarF.i(dtqyVar5.t);
                                                                                String str14 = String.format("%s_%s", dtqyVar5.d, elcvVarF.r().toString());
                                                                                dtqx dtqxVar3 = (dtqx) dtqyVar5.toBuilder();
                                                                                dtqxVar3.copyOnWrite();
                                                                                dtqy dtqyVar6 = (dtqy) dtqxVar3.instance;
                                                                                str14.getClass();
                                                                                dtqyVar6.b |= 524288;
                                                                                dtqyVar6.x = str14;
                                                                                dtqyVar5 = (dtqy) dtqxVar3.build();
                                                                            }
                                                                            final dugr dugrVar2 = dugrVar;
                                                                            dtrv dtrvVar2 = (dtrv) dtrwVar7.toBuilder();
                                                                            dtrvVar2.copyOnWrite();
                                                                            dtrw dtrwVar8 = (dtrw) dtrvVar2.instance;
                                                                            dtrwVar8.b |= 8;
                                                                            dtrwVar8.f = false;
                                                                            return dugrVar2.r(dugrVar2.r(dugrVar2.d.g((dtrw) dtrvVar2.build()), new eooz() { // from class: dubl
                                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                @Override // defpackage.eooz
                                                                                public final ListenableFuture a(Object obj3) {
                                                                                    long jA;
                                                                                    dtqy dtqyVar7 = dtqyVar5;
                                                                                    dtqy dtqyVar8 = (dtqy) obj3;
                                                                                    if (dtqyVar8 == null || !dugr.u(dtqyVar7, dtqyVar8)) {
                                                                                        jA = dugrVar2.m.a();
                                                                                    } else {
                                                                                        dtqu dtquVar = dtqyVar8.c;
                                                                                        if (dtquVar == null) {
                                                                                            dtquVar = dtqu.a;
                                                                                        }
                                                                                        jA = dtquVar.d;
                                                                                    }
                                                                                    dtqu dtquVar2 = dtqyVar7.c;
                                                                                    if (dtquVar2 == null) {
                                                                                        dtquVar2 = dtqu.a;
                                                                                    }
                                                                                    dtqt dtqtVar = (dtqt) dtquVar2.toBuilder();
                                                                                    dtqtVar.copyOnWrite();
                                                                                    dtqu dtquVar3 = (dtqu) dtqtVar.instance;
                                                                                    dtquVar3.b |= 2;
                                                                                    dtquVar3.d = jA;
                                                                                    dtqu dtquVar4 = (dtqu) dtqtVar.build();
                                                                                    dtqx dtqxVar4 = (dtqx) dtqyVar7.toBuilder();
                                                                                    dtqxVar4.copyOnWrite();
                                                                                    dtqy dtqyVar9 = (dtqy) dtqxVar4.instance;
                                                                                    dtquVar4.getClass();
                                                                                    dtqyVar9.c = dtquVar4;
                                                                                    dtqyVar9.b |= 1;
                                                                                    return eork.i((dtqy) dtqxVar4.build());
                                                                                }
                                                                            }), new eooz() { // from class: dufl
                                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                @Override // defpackage.eooz
                                                                                public final ListenableFuture a(Object obj3) {
                                                                                    final dtrw dtrwVar9 = dtrwVar7;
                                                                                    final dtqy dtqyVar7 = (dtqy) obj3;
                                                                                    durt.c("%s: Received new config for group: %s", "FileGroupManager", dtrwVar9.c);
                                                                                    eoiq eoiqVar = (eoiq) eoir.a.createBuilder();
                                                                                    String str15 = dtqyVar7.d;
                                                                                    eoiqVar.copyOnWrite();
                                                                                    eoir eoirVar = (eoir) eoiqVar.instance;
                                                                                    str15.getClass();
                                                                                    eoirVar.b |= 1;
                                                                                    eoirVar.c = str15;
                                                                                    String str16 = dtqyVar7.e;
                                                                                    eoiqVar.copyOnWrite();
                                                                                    eoir eoirVar2 = (eoir) eoiqVar.instance;
                                                                                    str16.getClass();
                                                                                    eoirVar2.b |= 4;
                                                                                    eoirVar2.e = str16;
                                                                                    int i15 = dtqyVar7.f;
                                                                                    eoiqVar.copyOnWrite();
                                                                                    eoir eoirVar3 = (eoir) eoiqVar.instance;
                                                                                    eoirVar3.b |= 2;
                                                                                    eoirVar3.d = i15;
                                                                                    long j = dtqyVar7.t;
                                                                                    eoiqVar.copyOnWrite();
                                                                                    eoir eoirVar4 = (eoir) eoiqVar.instance;
                                                                                    eoirVar4.b |= 64;
                                                                                    eoirVar4.i = j;
                                                                                    String str17 = dtqyVar7.u;
                                                                                    eoiqVar.copyOnWrite();
                                                                                    eoir eoirVar5 = (eoir) eoiqVar.instance;
                                                                                    str17.getClass();
                                                                                    eoirVar5.b |= 128;
                                                                                    eoirVar5.j = str17;
                                                                                    eoir eoirVar6 = (eoir) eoiqVar.build();
                                                                                    eokg eokgVar = (eokg) eokh.a.createBuilder();
                                                                                    eokz eokzVar = (eokz) ejwiVar3.c();
                                                                                    eokgVar.copyOnWrite();
                                                                                    eokh eokhVar = (eokh) eokgVar.instance;
                                                                                    eokhVar.c = eokzVar.a();
                                                                                    eokhVar.b |= 1;
                                                                                    eokh eokhVar2 = (eokh) eokgVar.build();
                                                                                    final dugr dugrVar3 = dugrVar2;
                                                                                    dugrVar3.b.j(eoirVar6, eokhVar2);
                                                                                    return dugrVar3.r(dugrVar3.o(dtqyVar7), new eooz() { // from class: dufx
                                                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                        @Override // defpackage.eooz
                                                                                        public final ListenableFuture a(Object obj4) throws IOException {
                                                                                            if (!((Boolean) obj4).booleanValue()) {
                                                                                                throw new IOException("Subscribing to group failed");
                                                                                            }
                                                                                            final dtqy dtqyVar8 = dtqyVar7;
                                                                                            final dtrw dtrwVar10 = dtrwVar9;
                                                                                            final dugr dugrVar4 = dugrVar3;
                                                                                            dtrv dtrvVar3 = (dtrv) dtrwVar10.toBuilder();
                                                                                            dtrvVar3.copyOnWrite();
                                                                                            dtrw dtrwVar11 = (dtrw) dtrvVar3.instance;
                                                                                            dtrwVar11.b |= 8;
                                                                                            dtrwVar11.f = false;
                                                                                            final dtrw dtrwVar12 = (dtrw) dtrvVar3.build();
                                                                                            final ListenableFuture listenableFutureG = dugrVar4.d.g(dtrwVar12);
                                                                                            dvaq dvaqVarE3 = dvaq.e(listenableFutureG);
                                                                                            eooz eoozVar4 = new eooz() { // from class: dudm
                                                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                                @Override // defpackage.eooz
                                                                                                public final ListenableFuture a(Object obj5) {
                                                                                                    return dugrVar4.d.l(dtrwVar12, dtqyVar8);
                                                                                                }
                                                                                            };
                                                                                            Executor executor2 = dugrVar4.h;
                                                                                            return dugrVar4.r(dvaqVarE3.g(eoozVar4, executor2).g(new eooz() { // from class: dudn
                                                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                                @Override // defpackage.eooz
                                                                                                public final ListenableFuture a(Object obj5) {
                                                                                                    if (((Boolean) obj5).booleanValue()) {
                                                                                                        return eorv.a;
                                                                                                    }
                                                                                                    dugrVar4.b.l(1036);
                                                                                                    return eork.h(new IOException("Failed to commit new group metadata to disk."));
                                                                                                }
                                                                                            }, executor2).g(new eooz() { // from class: dudo
                                                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                                @Override // defpackage.eooz
                                                                                                public final ListenableFuture a(Object obj5) {
                                                                                                    String str18 = dtqyVar8.d;
                                                                                                    return eorv.a;
                                                                                                }
                                                                                            }, executor2).g(new eooz() { // from class: dudp
                                                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                                @Override // defpackage.eooz
                                                                                                public final ListenableFuture a(Object obj5) {
                                                                                                    dtqy dtqyVar9 = (dtqy) eork.q(listenableFutureG);
                                                                                                    if (dtqyVar9 == null) {
                                                                                                        return eorv.a;
                                                                                                    }
                                                                                                    dugr dugrVar5 = dugrVar4;
                                                                                                    eoir eoirVarX = dugr.x(dtqyVar9);
                                                                                                    dtqu dtquVar = dtqyVar9.c;
                                                                                                    if (dtquVar == null) {
                                                                                                        dtquVar = dtqu.a;
                                                                                                    }
                                                                                                    dugrVar5.b.i(eoirVarX, dtquVar.g);
                                                                                                    ekgb.r(dtqyVar9);
                                                                                                    return eorv.a;
                                                                                                }
                                                                                            }, executor2), new eooz() { // from class: dubt
                                                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                                @Override // defpackage.eooz
                                                                                                public final ListenableFuture a(Object obj5) {
                                                                                                    ejwi ejwiVar4 = dugrVar4.j;
                                                                                                    if (ejwiVar4.g()) {
                                                                                                        dtqy dtqyVar9 = dtqyVar8;
                                                                                                        int iA8 = dvao.a(dtqyVar9.s);
                                                                                                        if (iA8 != 0 && iA8 != 1) {
                                                                                                            dtrw dtrwVar13 = dtrwVar10;
                                                                                                            dvcz dvczVar = (dvcz) ((ejxr) ejwiVar4.c()).get();
                                                                                                            int i16 = dtqyVar9.s;
                                                                                                            String str18 = dtrwVar13.c;
                                                                                                            return dvczVar.b();
                                                                                                        }
                                                                                                    }
                                                                                                    return eork.i(true);
                                                                                                }
                                                                                            });
                                                                                        }
                                                                                    });
                                                                                }
                                                                            });
                                                                        }
                                                                    }, executor));
                                                                    eooz eoozVar4 = new eooz() { // from class: dujc
                                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                        @Override // defpackage.eooz
                                                                        public final ListenableFuture a(Object obj2) {
                                                                            if (!((Boolean) obj2).booleanValue()) {
                                                                                return eorv.a;
                                                                            }
                                                                            final eooz eoozVar5 = eoozVar2;
                                                                            final dtrw dtrwVar7 = dtrwVar6;
                                                                            final duku dukuVar3 = dukuVar2;
                                                                            final ListenableFuture listenableFutureG = dukuVar3.d.g(dtrwVar7, false);
                                                                            dvaq dvaqVarE3 = dvaq.e(listenableFutureG);
                                                                            eooz eoozVar6 = new eooz() { // from class: dujm
                                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                @Override // defpackage.eooz
                                                                                public final ListenableFuture a(Object obj3) {
                                                                                    dtqy dtqyVar5 = (dtqy) obj3;
                                                                                    if (dtqyVar5 == null) {
                                                                                        return eork.i(dugq.PENDING);
                                                                                    }
                                                                                    eooz eoozVar7 = eoozVar5;
                                                                                    dtrw dtrwVar8 = dtrwVar7;
                                                                                    duku dukuVar4 = dukuVar3;
                                                                                    return dukuVar4.d.t(dtrwVar8, dtqyVar5, true, eoozVar7, new duri(dukuVar4.c, 1));
                                                                                }
                                                                            };
                                                                            Executor executor2 = dukuVar3.n;
                                                                            return dvaqVarE3.g(eoozVar6, executor2).g(new eooz() { // from class: dujn
                                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                @Override // defpackage.eooz
                                                                                public final ListenableFuture a(Object obj3) {
                                                                                    if (((dugq) obj3) == dugq.DOWNLOADED) {
                                                                                        ListenableFuture listenableFuture = listenableFutureG;
                                                                                        duku dukuVar4 = dukuVar3;
                                                                                        dtqy dtqyVar5 = (dtqy) eork.q(listenableFuture);
                                                                                        dtqyVar5.getClass();
                                                                                        dukuVar4.c.m(1034, dtqyVar5.d, dtqyVar5.f, dtqyVar5.t, dtqyVar5.u);
                                                                                    }
                                                                                    return eorv.a;
                                                                                }
                                                                            }, executor2);
                                                                        }
                                                                    };
                                                                    Executor executor2 = dukuVar2.n;
                                                                    return dvaqVarE2.g(eoozVar4, executor2).f(new ejvr() { // from class: dujd
                                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                        @Override // defpackage.ejvr
                                                                        public final Object apply(Object obj2) {
                                                                            boolean z2 = duku.a;
                                                                            return true;
                                                                        }
                                                                    }, executor2);
                                                                } catch (duaf e) {
                                                                    e = e;
                                                                    durt.o("%s %s", "MDDManager", e.getClass());
                                                                    return eork.h(e);
                                                                } catch (dubg e2) {
                                                                    e = e2;
                                                                    durt.o("%s %s", "MDDManager", e.getClass());
                                                                    return eork.h(e);
                                                                } catch (duok e3) {
                                                                    e = e3;
                                                                    durt.o("%s %s", "MDDManager", e.getClass());
                                                                    return eork.h(e);
                                                                } catch (IOException e4) {
                                                                    durt.h("%s %s", "MDDManager", e4.getClass());
                                                                    dukuVar2.i.a();
                                                                    return eork.h(e4);
                                                                }
                                                            }
                                                            durt.g("%s For AllowedReaders ALL_APPS policy, the device should be migrated to new key", "DataFileGroupValidator");
                                                            z = i10;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    dukuVar2.c.m(1020, dtqyVar3.d, dtqyVar3.f, dtqyVar3.t, dtqyVar3.u);
                                    return eork.i(Boolean.valueOf(z));
                                }
                                durt.h("%s Owner package = %s contains '|'", "DataFileGroupValidator", dtqyVar3.e);
                            }
                            z = i4;
                            dukuVar2.c.m(1020, dtqyVar3.d, dtqyVar3.f, dtqyVar3.t, dtqyVar3.u);
                            return eork.i(Boolean.valueOf(z));
                        }
                    }, dukuVar.n), IOException.class, new eooz() { // from class: dttn
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.eooz
                        public final ListenableFuture a(Object obj) {
                            durt.k((IOException) obj, "%s: IOException while adding group for download", "MobileDataDownload");
                            return eork.i(false);
                        }
                    }, dtvlVar.i);
                } catch (evtj e) {
                    durt.k(e, "%s: Unable to convert from DataFileGroup to DataFileGroupInternal.", "MobileDataDownload");
                    return eork.i(false);
                }
            }
        }, this.i);
        eoiq eoiqVar = (eoiq) eoir.a.createBuilder();
        dtmk dtmkVar = (dtmk) dtmhVar;
        dtns dtnsVar = dtmkVar.a;
        String str = dtnsVar.c;
        eoiqVar.copyOnWrite();
        eoir eoirVar = (eoir) eoiqVar.instance;
        str.getClass();
        eoirVar.b |= 1;
        eoirVar.c = str;
        long j = dtnsVar.h;
        eoiqVar.copyOnWrite();
        eoir eoirVar2 = (eoir) eoiqVar.instance;
        eoirVar2.b |= 64;
        eoirVar2.i = j;
        String str2 = dtnsVar.i;
        eoiqVar.copyOnWrite();
        eoir eoirVar3 = (eoir) eoiqVar.instance;
        str2.getClass();
        eoirVar3.b |= 128;
        eoirVar3.j = str2;
        boolean zG = dtmkVar.b.g();
        eoiqVar.copyOnWrite();
        eoir eoirVar4 = (eoir) eoiqVar.instance;
        eoirVar4.b |= 32;
        eoirVar4.h = zG;
        boolean zG2 = dtmkVar.c.g();
        eoiqVar.copyOnWrite();
        eoir eoirVar5 = (eoir) eoiqVar.instance;
        eoirVar5.b |= 256;
        eoirVar5.k = zG2;
        int i = dtnsVar.e;
        eoiqVar.copyOnWrite();
        eoir eoirVar6 = (eoir) eoiqVar.instance;
        eoirVar6.b |= 2;
        eoirVar6.d = i;
        String str3 = dtnsVar.d;
        eoiqVar.copyOnWrite();
        eoir eoirVar7 = (eoir) eoiqVar.instance;
        str3.getClass();
        eoirVar7.b |= 4;
        eoirVar7.e = str3;
        int size = dtnsVar.g.size();
        eoiqVar.copyOnWrite();
        eoir eoirVar8 = (eoir) eoiqVar.instance;
        eoirVar8.b |= 8;
        eoirVar8.f = size;
        final eoir eoirVar9 = (eoir) eoiqVar.build();
        x(3, listenableFutureB, jB, eoirVar9, new dtvk() { // from class: dtup
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.dtvk
            public final eoir a(Object obj) {
                return eoirVar9;
            }
        }, new dtvj() { // from class: dtuq
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.dtvj
            public final int a(Object obj) {
                return ((Boolean) obj).booleanValue() ? 3 : 4;
            }
        });
        return listenableFutureB;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dtsl
    public final ListenableFuture b() {
        final duku dukuVar = this.d;
        return this.p.b(new eooy() { // from class: dtth
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooy
            public final ListenableFuture a() {
                durt.b("%s Clearing MDD internal storage", "MDDManager");
                dvaq dvaqVarE = dvaq.e(eorv.a);
                final duku dukuVar2 = dukuVar;
                eooz eoozVar = new eooz() { // from class: dujf
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.eooz
                    public final ListenableFuture a(Object obj) {
                        return dukuVar2.b();
                    }
                };
                Executor executor = dukuVar2.n;
                return dvaqVarE.g(eoozVar, executor).g(new eooz() { // from class: dujh
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.eooz
                    public final ListenableFuture a(Object obj) {
                        duku dukuVar3 = dukuVar2;
                        Context context = dukuVar3.b;
                        duiv.b(context);
                        duuj.a(context, "gms_icing_mdd_manager_metadata", dukuVar3.m).edit().clear().commit();
                        duku.a = false;
                        return eorv.a;
                    }
                }, executor).g(new eooz() { // from class: duji
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.eooz
                    public final ListenableFuture a(Object obj) {
                        return dukuVar2.q.a();
                    }
                }, executor);
            }
        }, this.i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dtsl
    public final ListenableFuture c(final dtoz dtozVar) {
        return eika.i(new eooy() { // from class: dtsq
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooy
            public final ListenableFuture a() {
                final dtvl dtvlVar = this.a;
                final dtoz dtozVar2 = dtozVar;
                return eika.k(dtvlVar.q(dtozVar2), new eooz() { // from class: dtta
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.eooz
                    public final ListenableFuture a(Object obj) {
                        duan duanVar = (duan) obj;
                        int iB = duanVar.b() - 1;
                        if (iB == 1) {
                            return duanVar.c();
                        }
                        if (iB == 2) {
                            return eork.i(duanVar.a());
                        }
                        final dtoz dtozVar3 = dtozVar2;
                        final dtvl dtvlVar2 = dtvlVar;
                        dtrv dtrvVar = (dtrv) dtrw.a.createBuilder();
                        dtrvVar.copyOnWrite();
                        dtrw dtrwVar = (dtrw) dtrvVar.instance;
                        dtrwVar.b = 1 | dtrwVar.b;
                        dtmn dtmnVar = (dtmn) dtozVar3;
                        dtrwVar.c = dtmnVar.a;
                        String packageName = dtvlVar2.a.getPackageName();
                        dtrvVar.copyOnWrite();
                        dtrw dtrwVar2 = (dtrw) dtrvVar.instance;
                        packageName.getClass();
                        dtrwVar2.b = 2 | dtrwVar2.b;
                        dtrwVar2.d = packageName;
                        ejwi ejwiVar = dtmnVar.b;
                        if (ejwiVar.g()) {
                            String strA = dtvy.a((Account) ejwiVar.c());
                            dtrvVar.copyOnWrite();
                            dtrw dtrwVar3 = (dtrw) dtrvVar.instance;
                            dtrwVar3.b |= 4;
                            dtrwVar3.e = strA;
                        }
                        final dtrw dtrwVar4 = (dtrw) dtrvVar.build();
                        try {
                            ejwi ejwiVar2 = ((dtmn) dtozVar3).d;
                            final ejwi ejwiVarJ = ejwiVar2.g() ? ejwi.j(duub.a((dtoa) ejwiVar2.c())) : ejud.a;
                            final duab duabVarC = duab.c(dtmnVar.a, dtmnVar.b);
                            final eosa eosaVar = new eosa(new Callable() { // from class: dtty
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.concurrent.Callable
                                public final Object call() {
                                    return null;
                                }
                            });
                            dvaq dvaqVarE = dvaq.e(eosaVar);
                            eooz eoozVar = new eooz() { // from class: dtue
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.eooz
                                public final ListenableFuture a(Object obj2) {
                                    dtvl dtvlVar3 = dtvlVar2;
                                    return dtvlVar3.d.e(dtrwVar4, ejwiVarJ, dtvlVar3.l);
                                }
                            };
                            Executor executor = dtvlVar2.i;
                            final dvaq dvaqVarF = dvaqVarE.g(eoozVar, executor).g(new eooz() { // from class: dtun
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.eooz
                                public final ListenableFuture a(Object obj2) {
                                    dtrw dtrwVar5 = dtrwVar4;
                                    dtqy dtqyVar = (dtqy) obj2;
                                    dtvl dtvlVar3 = dtvlVar2;
                                    ejwi ejwiVarO = dtvl.o(dtrwVar5, dtqyVar, dtvlVar3.f);
                                    dtmn dtmnVar2 = (dtmn) dtozVar3;
                                    ejwi ejwiVar3 = dtmnVar2.b;
                                    return dtvl.u(dtqyVar, ejwiVarO, ejwiVar3.g() ? dtvy.a((Account) ejwiVar3.c()) : null, dtlz.DOWNLOADED, dtmnVar2.f, dtvlVar3.d, dtvlVar3.i, dtvlVar3.e);
                                }
                            }, executor).f(new dtux(), executor);
                            final dvaq dvaqVarG = dvaq.e(dtvlVar2.h.b(((duaa) duabVarC).a, dvaqVarF)).g(new eooz() { // from class: dtuy
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.eooz
                                public final ListenableFuture a(Object obj2) {
                                    eosaVar.run();
                                    return dvaqVarF;
                                }
                            }, executor);
                            dvaq dvaqVarG2 = dvaqVarG.g(new eooz() { // from class: dtuz
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.eooz
                                public final ListenableFuture a(Object obj2) {
                                    return dtvlVar2.h.e(((duaa) duabVarC).a);
                                }
                            }, executor).g(new eooz() { // from class: dtsr
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.eooz
                                public final ListenableFuture a(Object obj2) {
                                    return eork.i((dtma) eork.q(dvaqVarG));
                                }
                            }, executor);
                            eika.l(dvaqVarG2, new dtva(dtvlVar2, duabVarC), executor);
                            return dvaqVarG2;
                        } catch (evtj e) {
                            return eork.h(e);
                        }
                    }
                }, dtvlVar.i);
            }
        }, this.i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dtsl
    public final ListenableFuture d(final dtoz dtozVar) {
        durt.d("%s: downloadFileGroupWithForegroundService start for group %s package %s", "MobileDataDownload", ((dtmn) dtozVar).a, this.a.getPackageName());
        if (!this.k.g()) {
            return eork.h(new IllegalArgumentException("downloadFileGroupWithForegroundService: ForegroundDownloadService is not provided!"));
        }
        if (this.j.g()) {
            return eika.i(new eooy() { // from class: dtuv
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.eooy
                public final ListenableFuture a() {
                    final dtvl dtvlVar = this.a;
                    final dtoz dtozVar2 = dtozVar;
                    return eika.k(dtvlVar.q(dtozVar2), new eooz() { // from class: dtul
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.eooz
                        public final ListenableFuture a(Object obj) throws Resources.NotFoundException {
                            duan duanVar = (duan) obj;
                            int iB = duanVar.b() - 1;
                            if (iB == 1) {
                                return duanVar.c();
                            }
                            if (iB == 2) {
                                return eork.i(duanVar.a());
                            }
                            final dtoz dtozVar3 = dtozVar2;
                            final dtvl dtvlVar2 = dtvlVar;
                            dtqy dtqyVarD = duanVar.d();
                            Context context = dtvlVar2.a;
                            duac.c(context);
                            dtrv dtrvVar = (dtrv) dtrw.a.createBuilder();
                            dtrvVar.copyOnWrite();
                            dtrw dtrwVar = (dtrw) dtrvVar.instance;
                            dtrwVar.b |= 1;
                            dtmn dtmnVar = (dtmn) dtozVar3;
                            String str = dtmnVar.a;
                            dtrwVar.c = str;
                            String packageName = context.getPackageName();
                            dtrvVar.copyOnWrite();
                            dtrw dtrwVar2 = (dtrw) dtrvVar.instance;
                            packageName.getClass();
                            dtrwVar2.b |= 2;
                            dtrwVar2.d = packageName;
                            ejwi ejwiVar = dtmnVar.b;
                            if (ejwiVar.g()) {
                                String strA = dtvy.a((Account) ejwiVar.c());
                                dtrvVar.copyOnWrite();
                                dtrw dtrwVar3 = (dtrw) dtrvVar.instance;
                                dtrwVar3.b |= 4;
                                dtrwVar3.e = strA;
                            }
                            final dtrw dtrwVar4 = (dtrw) dtrvVar.build();
                            duab duabVarC = duab.c(str, ejwiVar);
                            dtrk dtrkVar = dtqyVarD.n;
                            if (dtrkVar == null) {
                                dtrkVar = dtrk.a;
                            }
                            int iA = dtrh.a(dtrkVar.d);
                            if (iA == 0) {
                                iA = 1;
                            }
                            ejwi ejwiVar2 = dtmnVar.d;
                            if (ejwiVar2.g()) {
                                try {
                                    iA = dtrh.a(duub.a((dtoa) ejwiVar2.c()).d);
                                    if (iA == 0) {
                                        iA = 1;
                                    }
                                } catch (evtj unused) {
                                }
                            }
                            int i = iA - 1;
                            String string = (i == 0 || i == 2) ? dtvlVar2.a.getResources().getString(R.string.mdd_notification_download_paused_wifi) : dtvlVar2.a.getResources().getString(R.string.mdd_notification_download_paused);
                            Context context2 = dtvlVar2.a;
                            kwx kwxVar = new kwx(context2);
                            String str2 = dtmnVar.a;
                            duab duabVarC2 = duab.c(str2, dtmnVar.b);
                            kvq kvqVarB = duac.b(context2);
                            kvqVarB.i(str2);
                            kvqVarB.h(str2);
                            kvqVarB.g = null;
                            kvqVarB.r(android.R.drawable.stat_sys_download);
                            kvqVarB.o(true);
                            kvqVarB.q(0, 0, false);
                            int i2 = dtmnVar.g;
                            int iHashCode = str2.hashCode();
                            if (i2 == 2) {
                                ejwi ejwiVar3 = dtvlVar2.k;
                                String str3 = ((duaa) duabVarC2).a;
                                Intent intent = new Intent(context2, (Class<?>) ejwiVar3.c());
                                intent.setPackage(context2.getPackageName());
                                intent.putExtra("cancel-action", iHashCode);
                                intent.putExtra("key", str3);
                                PendingIntent foregroundService = PendingIntent.getForegroundService(context2, iHashCode, ebsn.f(intent, 1140850688, 0), 1140850688);
                                String string2 = context2.getResources().getString(R.string.mdd_notification_action_cancel);
                                foregroundService.getClass();
                                kvqVarB.e(new kve(android.R.drawable.stat_sys_warning, string2, foregroundService).a());
                                kwxVar.g(iHashCode, kvqVarB.a());
                            }
                            dtvh dtvhVar = new dtvh(dtvlVar2, duabVarC2, dtozVar3, kvqVarB, kwxVar, iHashCode, string);
                            Object objC = dtvlVar2.j.c();
                            synchronized (duvp.class) {
                                HashMap map = ((duvp) objC).c;
                                if (!map.containsKey(str2)) {
                                    duvo duvoVar = new duvo((duvp) objC, str2, dtvhVar);
                                    final duag duagVar = ((duvp) objC).d;
                                    map.put(str2, new ecgv(duvoVar, new ecgt() { // from class: duvm
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.ecgt
                                        public final long a() {
                                            return duagVar.a();
                                        }
                                    }, 1000L, TimeUnit.MILLISECONDS));
                                }
                            }
                            try {
                                ejwi ejwiVar4 = ((dtmn) dtozVar3).d;
                                final ejwi ejwiVarJ = ejwiVar4.g() ? ejwi.j(duub.a((dtoa) ejwiVar4.c())) : ejud.a;
                                final eosa eosaVar = new eosa(new Callable() { // from class: dttv
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.concurrent.Callable
                                    public final Object call() {
                                        return null;
                                    }
                                });
                                dvaq dvaqVarE = dvaq.e(eosaVar);
                                eooz eoozVar = new eooz() { // from class: dttw
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.eooz
                                    public final ListenableFuture a(Object obj2) {
                                        dtvl dtvlVar3 = dtvlVar2;
                                        return dtvlVar3.d.e(dtrwVar4, ejwiVarJ, dtvlVar3.l);
                                    }
                                };
                                Executor executor = dtvlVar2.i;
                                final dvaq dvaqVarF = dvaqVarE.g(eoozVar, executor).g(new eooz() { // from class: dttx
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.eooz
                                    public final ListenableFuture a(Object obj2) {
                                        dtrw dtrwVar5 = dtrwVar4;
                                        dtqy dtqyVar = (dtqy) obj2;
                                        dtvl dtvlVar3 = dtvlVar2;
                                        ejwi ejwiVarO = dtvl.o(dtrwVar5, dtqyVar, dtvlVar3.f);
                                        dtmn dtmnVar2 = (dtmn) dtozVar3;
                                        ejwi ejwiVar5 = dtmnVar2.b;
                                        return dtvl.u(dtqyVar, ejwiVarO, ejwiVar5.g() ? dtvy.a((Account) ejwiVar5.c()) : null, dtlz.DOWNLOADED, dtmnVar2.f, dtvlVar3.d, dtvlVar3.i, dtvlVar3.e);
                                    }
                                }, executor).f(new dtux(), executor);
                                ListenableFuture listenableFutureK = eika.k(dtvlVar2.g.b(((duaa) duabVarC).a, dvaqVarF), new eooz() { // from class: dttz
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.eooz
                                    public final ListenableFuture a(Object obj2) {
                                        eosaVar.run();
                                        return dvaqVarF;
                                    }
                                }, executor);
                                eika.l(listenableFutureK, new dtvb(dtvhVar), executor);
                                return listenableFutureK;
                            } catch (evtj e) {
                                return eork.h(e);
                            }
                        }
                    }, dtvlVar.i);
                }
            }, this.i);
        }
        dtov dtovVarA = dtox.a();
        dtovVarA.a = dtow.DOWNLOAD_MONITOR_NOT_PROVIDED_ERROR;
        dtovVarA.b = "downloadFileGroupWithForegroundService: Download Monitor is not provided!";
        return eork.h(dtovVarA.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dtsl
    public final ListenableFuture e(final dtqa dtqaVar) {
        long jB = this.m.b();
        ListenableFuture listenableFutureB = this.p.b(new eooy() { // from class: dttb
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooy
            public final ListenableFuture a() {
                dtrv dtrvVar = (dtrv) dtrw.a.createBuilder();
                dtrvVar.copyOnWrite();
                dtrw dtrwVar = (dtrw) dtrvVar.instance;
                dtrwVar.b |= 1;
                final dtqa dtqaVar2 = dtqaVar;
                dtrwVar.c = ((dtmp) dtqaVar2).a;
                final dtvl dtvlVar = this.a;
                String packageName = dtvlVar.a.getPackageName();
                dtrvVar.copyOnWrite();
                dtrw dtrwVar2 = (dtrw) dtrvVar.instance;
                packageName.getClass();
                dtrwVar2.b |= 2;
                dtrwVar2.d = packageName;
                final dtrw dtrwVar3 = (dtrw) dtrvVar.build();
                return eika.k(dtvlVar.d.g(dtrwVar3, true), new eooz() { // from class: dtuk
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.eooz
                    public final ListenableFuture a(Object obj) {
                        dtqa dtqaVar3 = dtqaVar2;
                        dtqy dtqyVar = (dtqy) obj;
                        if (dtqyVar == null) {
                            durt.c("%s: File group with name %s not found", "MobileDataDownload", ((dtmp) dtqaVar3).a);
                        } else {
                            durt.c("%s: File group with name %s found", "MobileDataDownload", ((dtmp) dtqaVar3).a);
                        }
                        return dtvlVar.v(dtrwVar3, dtqyVar, true, ((dtmp) dtqaVar3).b);
                    }
                }, dtvlVar.i);
            }
        }, this.i);
        eoiq eoiqVar = (eoiq) eoir.a.createBuilder();
        eoiqVar.copyOnWrite();
        eoir eoirVar = (eoir) eoiqVar.instance;
        eoirVar.b |= 1;
        eoirVar.c = ((dtmp) dtqaVar).a;
        eoiqVar.copyOnWrite();
        eoir eoirVar2 = (eoir) eoiqVar.instance;
        eoirVar2.b |= 32;
        eoirVar2.h = false;
        eoiqVar.copyOnWrite();
        eoir eoirVar3 = (eoir) eoiqVar.instance;
        eoirVar3.b |= 2;
        eoirVar3.d = -1;
        eoiqVar.copyOnWrite();
        eoir eoirVar4 = (eoir) eoiqVar.instance;
        eoirVar4.b |= 64;
        eoirVar4.i = -1L;
        x(4, listenableFutureB, jB, (eoir) eoiqVar.build(), new dtvk() { // from class: dttc
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.dtvk
            public final eoir a(Object obj) {
                return dtvl.p((dtma) obj);
            }
        }, new dtvj() { // from class: dttd
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.dtvj
            public final int a(Object obj) {
                return 3;
            }
        });
        return listenableFutureB;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dtsl
    public final ListenableFuture f(final dtqc dtqcVar) {
        return this.p.b(new eooy() { // from class: dtsy
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooy
            public final ListenableFuture a() {
                final dtvl dtvlVar = this.a;
                ListenableFuture listenableFutureF = dtvlVar.d.f();
                final dtqc dtqcVar2 = dtqcVar;
                ejvr ejvrVar = new ejvr() { // from class: dttf
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejvr
                    public final Object apply(Object obj) {
                        List<duon> list = (List) obj;
                        int i = ekgb.d;
                        ekfw ekfwVar = new ekfw();
                        if (((dtmr) dtqcVar2).a) {
                            ekfwVar.j(list);
                            return ekfwVar.g();
                        }
                        for (duon duonVar : list) {
                            duonVar.b();
                            duonVar.a();
                            ekfwVar.h(duonVar);
                        }
                        return ekfwVar.g();
                    }
                };
                Executor executor = dtvlVar.i;
                return eika.k(eika.j(listenableFutureF, ejvrVar, executor), new eooz() { // from class: dttg
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: E */
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // defpackage.eooz
                    public final ListenableFuture a(Object obj) {
                        ekgb ekgbVar = (ekgb) obj;
                        int i = ekgb.d;
                        ListenableFuture listenableFutureI = eork.i(new ekfw());
                        int size = ekgbVar.size();
                        int i2 = 0;
                        while (true) {
                            final dtvl dtvlVar2 = dtvlVar;
                            if (i2 >= size) {
                                return eika.j(listenableFutureI, new ejvr() { // from class: dttt
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.ejvr
                                    public final Object apply(Object obj2) {
                                        return ((ekfw) obj2).g();
                                    }
                                }, dtvlVar2.i);
                            }
                            final dtqc dtqcVar3 = dtqcVar2;
                            final duon duonVar = (duon) ekgbVar.get(i2);
                            listenableFutureI = eika.k(listenableFutureI, new eooz() { // from class: dtts
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.eooz
                                public final ListenableFuture a(Object obj2) {
                                    final ekfw ekfwVar = (ekfw) obj2;
                                    duon duonVar2 = duonVar;
                                    dtrw dtrwVarB = duonVar2.b();
                                    dtqy dtqyVarA = duonVar2.a();
                                    boolean z = dtrwVarB.f;
                                    boolean z2 = ((dtmr) dtqcVar3).b;
                                    dtvl dtvlVar3 = dtvlVar2;
                                    return eika.j(dtvlVar3.v(dtrwVarB, dtqyVarA, z, z2), new ejvr() { // from class: dtum
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.ejvr
                                        public final Object apply(Object obj3) {
                                            ekfw ekfwVar2 = ekfwVar;
                                            dtma dtmaVar = (dtma) obj3;
                                            if (dtmaVar != null) {
                                                ekfwVar2.h(dtmaVar);
                                            }
                                            return ekfwVar2;
                                        }
                                    }, dtvlVar3.i);
                                }
                            }, dtvlVar2.i);
                            i2++;
                        }
                    }
                }, executor);
            }
        }, this.i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0034  */
    @Override // defpackage.dtsl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ListenableFuture g(String str) {
        char c;
        switch (str.hashCode()) {
            case -2105562759:
                if (!str.equals("MDD.MAINTENANCE.PERIODIC.GCM.TASK")) {
                    c = 65535;
                    break;
                } else {
                    c = 0;
                    break;
                }
            case -1202768674:
                if (str.equals("MDD.CELLULAR.CHARGING.PERIODIC.TASK")) {
                    c = 2;
                    break;
                }
                break;
            case -69128772:
                if (str.equals("MDD.CHARGING.PERIODIC.TASK")) {
                    c = 1;
                    break;
                }
                break;
            case 437964371:
                if (str.equals("MDD.WIFI.CHARGING.PERIODIC.TASK")) {
                    c = 3;
                    break;
                }
                break;
        }
        if (c == 0) {
            dvap dvapVar = this.p;
            final duku dukuVar = this.d;
            return dvapVar.b(new eooy() { // from class: dtsw
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.eooy
                public final ListenableFuture a() {
                    durt.b("%s Running maintenance", "MDDManager");
                    final duku dukuVar2 = dukuVar;
                    return dvaq.e(dukuVar2.h()).g(new eooz() { // from class: dukf
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.eooz
                        public final ListenableFuture a(Object obj) {
                            duku dukuVar3 = dukuVar2;
                            if (!dukuVar3.p.D()) {
                                return eork.i(-1);
                            }
                            dvaq dvaqVarE = dvaq.e(dukuVar3.q.c());
                            ejvr ejvrVar = new ejvr() { // from class: dujt
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ejvr
                                public final Object apply(Object obj2) {
                                    boolean z = duku.a;
                                    durt.e((IOException) obj2, "Failed to update days since last maintenance", new Object[0]);
                                    return ejwi.j(-1);
                                }
                            };
                            eoqg eoqgVar = eoqg.a;
                            return dvaqVarE.c(IOException.class, ejvrVar, eoqgVar).f(new ejvr() { // from class: duju
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ejvr
                                public final Object apply(Object obj2) {
                                    ejwi ejwiVar = (ejwi) obj2;
                                    boolean z = duku.a;
                                    if (!ejwiVar.g()) {
                                        return -1;
                                    }
                                    Integer num = (Integer) ejwiVar.c();
                                    if (num.intValue() < 0) {
                                        return -1;
                                    }
                                    return num;
                                }
                            }, eoqgVar);
                        }
                    }, eoqg.a).g(new eooz() { // from class: dukg
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        /* JADX DEBUG: Multi-variable search result rejected for r8v0, resolved type: E */
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // defpackage.eooz
                        public final ListenableFuture a(Object obj) {
                            ListenableFuture listenableFutureC;
                            ListenableFuture listenableFutureH;
                            Integer num = (Integer) obj;
                            ArrayList arrayList = new ArrayList();
                            durt.b("%s checkResetTrigger", "MDDManager");
                            final duku dukuVar3 = dukuVar2;
                            arrayList.add(eika.k(dukuVar3.h(), new eooz() { // from class: dukp
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.eooz
                                public final ListenableFuture a(Object obj2) {
                                    duku dukuVar4 = dukuVar3;
                                    SharedPreferences sharedPreferencesA = duuj.a(dukuVar4.b, "gms_icing_mdd_manager_metadata", dukuVar4.m);
                                    if (!sharedPreferencesA.contains("gms_icing_mdd_reset_trigger")) {
                                        sharedPreferencesA.edit().putInt("gms_icing_mdd_reset_trigger", dukuVar4.p.l()).commit();
                                    }
                                    int i = sharedPreferencesA.getInt("gms_icing_mdd_reset_trigger", 0);
                                    int iL = dukuVar4.p.l();
                                    if (i >= iL) {
                                        return eorv.a;
                                    }
                                    sharedPreferencesA.edit().putInt("gms_icing_mdd_reset_trigger", iL).commit();
                                    durt.b("%s Received reset trigger. Clearing all Mdd data.", "MDDManager");
                                    dukuVar4.c.l(1045);
                                    return dukuVar4.b();
                                }
                            }, dukuVar3.n));
                            dtpi dtpiVar = dukuVar3.p;
                            if (dtpiVar.O()) {
                                final dugr dugrVar = dukuVar3.d;
                                arrayList.add(dugrVar.m(new eooz() { // from class: dugg
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.eooz
                                    public final ListenableFuture a(Object obj2) {
                                        final duon duonVar = (duon) obj2;
                                        final dtqy dtqyVarA = duonVar.a();
                                        for (final dtqs dtqsVar : dtqyVarA.p) {
                                            int iA = dtqw.a(dtqyVarA.k);
                                            if (iA == 0) {
                                                iA = 1;
                                            }
                                            final dugr dugrVar2 = dugrVar;
                                            final dtsd dtsdVarA = duob.a(dtqsVar, iA);
                                            final dunz dunzVar = dugrVar2.e;
                                            eika.f(dvaq.e(dunzVar.g(dtsdVarA)).g(new eooz() { // from class: dumq
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // defpackage.eooz
                                                public final ListenableFuture a(Object obj3) {
                                                    final dtsh dtshVar = (dtsh) obj3;
                                                    dtru dtruVarB = dtru.b(dtshVar.d);
                                                    if (dtruVarB == null) {
                                                        dtruVarB = dtru.NONE;
                                                    }
                                                    if (dtruVarB != dtru.DOWNLOAD_COMPLETE) {
                                                        return eorv.a;
                                                    }
                                                    final dtqs dtqsVar2 = dtqsVar;
                                                    final dtsd dtsdVar = dtsdVarA;
                                                    final dunz dunzVar2 = dunzVar;
                                                    dvaq dvaqVarE = dvaq.e(dunzVar2.e(dtsdVar));
                                                    eooz eoozVar = new eooz() { // from class: dune
                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        @Override // defpackage.eooz
                                                        public final ListenableFuture a(Object obj4) throws dtox {
                                                            Uri uri = (Uri) obj4;
                                                            if (uri == null) {
                                                                dtov dtovVarA = dtox.a();
                                                                dtovVarA.a = dtow.DOWNLOADED_FILE_NOT_FOUND_ERROR;
                                                                throw dtovVarA.a();
                                                            }
                                                            dtsh dtshVar2 = dtshVar;
                                                            dunz dunzVar3 = dunzVar2;
                                                            if (!dtshVar2.e) {
                                                                dtqs dtqsVar3 = dtqsVar2;
                                                                duqr.c(dunzVar3.e, dtqsVar3, uri, dtqsVar3.g);
                                                            } else if (!dunzVar3.e.h(uri)) {
                                                                dtov dtovVarA2 = dtox.a();
                                                                dtovVarA2.a = dtow.DOWNLOADED_FILE_NOT_FOUND_ERROR;
                                                                throw dtovVarA2.a();
                                                            }
                                                            return eorv.a;
                                                        }
                                                    };
                                                    Executor executor = dunzVar2.l;
                                                    return dvaqVarE.g(eoozVar, executor).d(dtox.class, new eooz() { // from class: dunf
                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        @Override // defpackage.eooz
                                                        public final ListenableFuture a(Object obj4) {
                                                            durt.h("%s: reVerifyFile lost or corrupted code %s", "SharedFileManager", ((dtox) obj4).a);
                                                            dtsg dtsgVar = (dtsg) dtshVar.toBuilder();
                                                            dtru dtruVar = dtru.CORRUPTED;
                                                            dtsgVar.copyOnWrite();
                                                            dtsh dtshVar2 = (dtsh) dtsgVar.instance;
                                                            dtshVar2.d = dtruVar.h;
                                                            dtshVar2.b |= 2;
                                                            dtsh dtshVar3 = (dtsh) dtsgVar.build();
                                                            dunz dunzVar3 = dunzVar2;
                                                            return dvaq.e(dunzVar3.c.h(dtsdVar, dtshVar3)).g(new eooz() { // from class: dunu
                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                @Override // defpackage.eooz
                                                                public final ListenableFuture a(Object obj5) throws IOException, duoa {
                                                                    duoa duoaVar = new duoa();
                                                                    if (((Boolean) obj5).booleanValue()) {
                                                                        throw duoaVar;
                                                                    }
                                                                    throw new IOException("failed to save sharedFilesMetadata", duoaVar);
                                                                }
                                                            }, dunzVar3.l);
                                                        }
                                                    }, executor);
                                                }
                                            }, dunzVar.l), duoa.class, new eooz() { // from class: dugh
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // defpackage.eooz
                                                public final ListenableFuture a(Object obj3) {
                                                    durt.g("%s: Missing file. Logging and deleting file group.", "FileGroupManager");
                                                    dugr dugrVar3 = dugrVar2;
                                                    dugr.C(1062, dugrVar3.b, dtqyVarA);
                                                    if (!dugrVar3.k.z()) {
                                                        return eorv.a;
                                                    }
                                                    return dugrVar3.r(dugrVar3.d.i(duonVar.b()), new eooz() { // from class: dubo
                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        @Override // defpackage.eooz
                                                        public final ListenableFuture a(Object obj4) {
                                                            return eorv.a;
                                                        }
                                                    });
                                                }
                                            }, dugrVar2.h);
                                        }
                                        return eorv.a;
                                    }
                                }));
                            }
                            if (dtpiVar.R()) {
                                final dugr dugrVar2 = dukuVar3.d;
                                arrayList.add(dugrVar2.r(dugrVar2.d.d(), new eooz() { // from class: duel
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.eooz
                                    public final ListenableFuture a(Object obj2) {
                                        ArrayList arrayList2 = new ArrayList();
                                        Iterator it = ((List) obj2).iterator();
                                        while (true) {
                                            final dugr dugrVar3 = dugrVar2;
                                            if (!it.hasNext()) {
                                                return dvat.a(arrayList2).a(new Callable() { // from class: duct
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // java.util.concurrent.Callable
                                                    public final Object call() {
                                                        return null;
                                                    }
                                                }, dugrVar3.h);
                                            }
                                            final dtrw dtrwVar = (dtrw) it.next();
                                            if (!dugrVar3.v(dtrwVar.d)) {
                                                arrayList2.add(dugrVar3.r(dugrVar3.d.g(dtrwVar), new eooz() { // from class: ducs
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // defpackage.eooz
                                                    public final ListenableFuture a(Object obj3) {
                                                        if (((dtqy) obj3) == null) {
                                                            return eorv.a;
                                                        }
                                                        dtrw dtrwVar2 = dtrwVar;
                                                        final dugr dugrVar4 = dugrVar3;
                                                        durt.d("%s: Deleting file group %s for uninstalled app %s", "FileGroupManager", dtrwVar2.c, dtrwVar2.d);
                                                        dugrVar4.b.l(1049);
                                                        return dugrVar4.r(dugrVar4.d.i(dtrwVar2), new eooz() { // from class: ducc
                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                            @Override // defpackage.eooz
                                                            public final ListenableFuture a(Object obj4) {
                                                                if (!((Boolean) obj4).booleanValue()) {
                                                                    dugrVar4.b.l(1036);
                                                                }
                                                                return eorv.a;
                                                            }
                                                        });
                                                    }
                                                }));
                                            }
                                        }
                                    }
                                }));
                            }
                            if (dtpiVar.Q()) {
                                final dugr dugrVar3 = dukuVar3.d;
                                ejwi ejwiVar = dugrVar3.g;
                                if (ejwiVar.g()) {
                                    try {
                                        dtvx dtvxVar = (dtvx) ejwiVar.c();
                                        ekgb ekgbVarP = ekgb.p(dtvxVar.b.getAccountsByTypeForPackage("com.google", dtvxVar.a));
                                        ekhv ekhvVar = new ekhv();
                                        int i = ((ekoe) ekgbVarP).c;
                                        for (int i2 = 0; i2 < i; i2++) {
                                            Account account = (Account) ekgbVarP.get(i2);
                                            if (account.name != null && account.type != null) {
                                                ekhvVar.c(dtvy.a(account));
                                            }
                                        }
                                        final ekhx ekhxVarG = ekhvVar.g();
                                        listenableFutureH = dugrVar3.r(dugrVar3.d.d(), new eooz() { // from class: dubs
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.eooz
                                            public final ListenableFuture a(Object obj2) {
                                                ArrayList arrayList2 = new ArrayList();
                                                Iterator it = ((List) obj2).iterator();
                                                while (true) {
                                                    final dugr dugrVar4 = dugrVar3;
                                                    if (!it.hasNext()) {
                                                        return dvat.a(arrayList2).a(new Callable() { // from class: dudl
                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                            @Override // java.util.concurrent.Callable
                                                            public final Object call() {
                                                                return null;
                                                            }
                                                        }, dugrVar4.h);
                                                    }
                                                    final dtrw dtrwVar = (dtrw) it.next();
                                                    if (!dtrwVar.e.isEmpty() && !ekhxVarG.contains(dtrwVar.e)) {
                                                        arrayList2.add(dugrVar4.r(dugrVar4.d.g(dtrwVar), new eooz() { // from class: dudk
                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                            @Override // defpackage.eooz
                                                            public final ListenableFuture a(Object obj3) {
                                                                final dtqy dtqyVar = (dtqy) obj3;
                                                                if (dtqyVar == null) {
                                                                    return eorv.a;
                                                                }
                                                                dtrw dtrwVar2 = dtrwVar;
                                                                final dugr dugrVar5 = dugrVar4;
                                                                durt.d("%s: Deleting file group %s for removed account %s", "FileGroupManager", dtrwVar2.c, dtrwVar2.d);
                                                                dugr.C(1050, dugrVar5.b, dtqyVar);
                                                                return dugrVar5.r(dugrVar5.d.i(dtrwVar2), new eooz() { // from class: dugc
                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                    @Override // defpackage.eooz
                                                                    public final ListenableFuture a(Object obj4) {
                                                                        if (!((Boolean) obj4).booleanValue()) {
                                                                            dugr.C(1036, dugrVar5.b, dtqyVar);
                                                                        }
                                                                        return eorv.a;
                                                                    }
                                                                });
                                                            }
                                                        }));
                                                    }
                                                }
                                            }
                                        });
                                    } catch (RuntimeException e) {
                                        listenableFutureH = eork.h(e);
                                    }
                                } else {
                                    listenableFutureH = eorv.a;
                                }
                                arrayList.add(listenableFutureH);
                            }
                            dtpi dtpiVar2 = dukuVar3.p;
                            if (dtpiVar2.I()) {
                                final dugr dugrVar4 = dukuVar3.d;
                                arrayList.add(dugrVar4.m(new eooz() { // from class: dufz
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.eooz
                                    public final ListenableFuture a(Object obj2) {
                                        duon duonVar = (duon) obj2;
                                        dtrw dtrwVarB = duonVar.b();
                                        final dtqy dtqyVarA = duonVar.a();
                                        boolean z = dtrwVarB.f;
                                        final dugr dugrVar5 = dugrVar4;
                                        if (z && dutx.j(dtqyVarA)) {
                                            return dugrVar5.r((dugrVar5.k.I() && dutx.j(dtqyVarA)) ? dvaq.e(dugrVar5.k(dtqyVarA)).f(new ejvr() { // from class: duco
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // defpackage.ejvr
                                                public final Object apply(Object obj3) {
                                                    dugr dugrVar6 = dugrVar5;
                                                    dtqy dtqyVar = dtqyVarA;
                                                    ekgp ekgpVarC = dugrVar6.c(dugrVar6.b(dtqyVar), (ekgp) obj3);
                                                    for (dtqs dtqsVar : dtqyVar.p) {
                                                        if (!ekgpVarC.containsKey(dtqsVar)) {
                                                            durt.p("%s: Detected corruption of isolated structure for group %s %s", "FileGroupManager", dtqyVar.d, dtqsVar.c);
                                                            return false;
                                                        }
                                                    }
                                                    return true;
                                                }
                                            }, dugrVar5.h) : eork.i(true), new eooz() { // from class: dugf
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // defpackage.eooz
                                                public final ListenableFuture a(Object obj3) {
                                                    boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                                                    final dugr dugrVar6 = dugrVar5;
                                                    final dtqy dtqyVar = dtqyVarA;
                                                    if (zBooleanValue) {
                                                        dugrVar6.b.p(dugr.x(dtqyVar), 3);
                                                        return eorv.a;
                                                    }
                                                    dvaq dvaqVarE = dvaq.e(dugrVar6.d(dtqyVar));
                                                    eooz eoozVar = new eooz() { // from class: ducq
                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        @Override // defpackage.eooz
                                                        public final ListenableFuture a(Object obj4) {
                                                            dtqy dtqyVar2 = dtqyVar;
                                                            durt.q((dtox) obj4, "%s: Unable to correct isolated structure, returning null instead of group %s", "FileGroupManager", dtqyVar2.d);
                                                            dugrVar6.b.p(dugr.x(dtqyVar2), 5);
                                                            return eorv.a;
                                                        }
                                                    };
                                                    eoqg eoqgVar = eoqg.a;
                                                    return dvaqVarE.d(dtox.class, eoozVar, eoqgVar).g(new eooz() { // from class: ducr
                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        @Override // defpackage.eooz
                                                        public final ListenableFuture a(Object obj4) {
                                                            dugrVar6.b.p(dugr.x(dtqyVar), 4);
                                                            return eorv.a;
                                                        }
                                                    }, eoqgVar);
                                                }
                                            });
                                        }
                                        dugrVar5.b.p(dugr.x(dtqyVarA), 2);
                                        return eorv.a;
                                    }
                                }));
                            }
                            if (dtpiVar2.T()) {
                                final dubf dubfVar = dukuVar3.h;
                                ListenableFuture listenableFutureE = dubfVar.b.e();
                                eooz eoozVar = new eooz() { // from class: duat
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.eooz
                                    public final ListenableFuture a(Object obj2) {
                                        final ArrayList arrayList2 = new ArrayList();
                                        Iterator it = ((List) obj2).iterator();
                                        while (true) {
                                            final dubf dubfVar2 = dubfVar;
                                            if (!it.hasNext()) {
                                                return eika.k(dubfVar2.b.k(), new eooz() { // from class: duau
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // defpackage.eooz
                                                    public final ListenableFuture a(Object obj3) {
                                                        final dubf dubfVar3 = dubfVar2;
                                                        return eika.k(dubfVar3.b.m(arrayList2), new eooz() { // from class: duaw
                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                            @Override // defpackage.eooz
                                                            public final ListenableFuture a(Object obj4) {
                                                                if (!((Boolean) obj4).booleanValue()) {
                                                                    dubfVar3.e.l(1036);
                                                                    durt.g("%s: Failed to write back stale groups!", "ExpirationHandler");
                                                                }
                                                                return eorv.a;
                                                            }
                                                        }, dubfVar3.i);
                                                    }
                                                }, dubfVar2.i);
                                            }
                                            dtqy dtqyVar = (dtqy) it.next();
                                            TimeUnit timeUnit = TimeUnit.SECONDS;
                                            dtqu dtquVar = dtqyVar.c;
                                            if (dtquVar == null) {
                                                dtquVar = dtqu.a;
                                            }
                                            if (dutx.l(Math.min(timeUnit.toMillis(dtquVar.c), dutx.a(dtqyVar)), dubfVar2.k)) {
                                                dubfVar2.e.m(1052, dtqyVar.d, dtqyVar.f, dtqyVar.t, dtqyVar.u);
                                                if (dutx.j(dtqyVar)) {
                                                    dutx.f(dubfVar2.a, dubfVar2.g, dtqyVar, dubfVar2.f);
                                                }
                                            } else {
                                                arrayList2.add(dtqyVar);
                                            }
                                        }
                                    }
                                };
                                Executor executor = dubfVar.i;
                                arrayList.add(eika.k(eika.k(listenableFutureE, eoozVar, executor), new eooz() { // from class: duar
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.eooz
                                    public final ListenableFuture a(Object obj2) {
                                        final dubf dubfVar2 = dubfVar;
                                        ListenableFuture listenableFutureC2 = dubfVar2.b.c();
                                        eooz eoozVar2 = new eooz() { // from class: duap
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.eooz
                                            public final ListenableFuture a(Object obj3) {
                                                ArrayList arrayList2 = new ArrayList();
                                                Iterator it = ((List) obj3).iterator();
                                                while (true) {
                                                    final dubf dubfVar3 = dubfVar2;
                                                    if (!it.hasNext()) {
                                                        return eika.j(dubfVar3.b.j(arrayList2), new ejvr() { // from class: duax
                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                            @Override // defpackage.ejvr
                                                            public final Object apply(Object obj4) {
                                                                if (((Boolean) obj4).booleanValue()) {
                                                                    return null;
                                                                }
                                                                dubfVar3.e.l(1036);
                                                                durt.g("%s: Failed to remove expired groups!", "ExpirationHandler");
                                                                return null;
                                                            }
                                                        }, dubfVar3.i);
                                                    }
                                                    duon duonVar = (duon) it.next();
                                                    dtrw dtrwVarB = duonVar.b();
                                                    dtqy dtqyVarA = duonVar.a();
                                                    long jA = dutx.a(dtqyVarA);
                                                    Long lValueOf = Long.valueOf(jA);
                                                    durt.d("%s: Checking group %s with expiration date %s", "ExpirationHandler", dtqyVarA.d, lValueOf);
                                                    lValueOf.getClass();
                                                    if (dutx.l(jA, dubfVar3.k)) {
                                                        dubfVar3.e.m(1051, dtqyVarA.d, dtqyVarA.f, dtqyVarA.t, dtqyVarA.u);
                                                        durt.d("%s: Expired group %s with expiration date %s", "ExpirationHandler", dtqyVarA.d, lValueOf);
                                                        arrayList2.add(dtrwVarB);
                                                        if (dutx.j(dtqyVarA)) {
                                                            dutx.f(dubfVar3.a, dubfVar3.g, dtqyVarA, dubfVar3.f);
                                                        }
                                                    }
                                                }
                                            }
                                        };
                                        Executor executor2 = dubfVar2.i;
                                        return eika.k(eika.k(listenableFutureC2, eoozVar2, executor2), new eooz() { // from class: duav
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.eooz
                                            public final ListenableFuture a(Object obj3) {
                                                final dubf dubfVar3 = dubfVar2;
                                                ListenableFuture listenableFutureC3 = dubfVar3.b.c();
                                                eooz eoozVar3 = new eooz() { // from class: duao
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // defpackage.eooz
                                                    public final ListenableFuture a(Object obj4) {
                                                        final HashSet hashSet = new HashSet();
                                                        final ArrayList arrayList2 = new ArrayList();
                                                        Iterator it = ((List) obj4).iterator();
                                                        while (it.hasNext()) {
                                                            arrayList2.add(((duon) it.next()).a());
                                                        }
                                                        final dubf dubfVar4 = dubfVar3;
                                                        return eika.j(dubfVar4.b.e(), new ejvr() { // from class: duaz
                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                            @Override // defpackage.ejvr
                                                            public final Object apply(Object obj5) {
                                                                List list = arrayList2;
                                                                list.addAll((List) obj5);
                                                                Iterator it2 = list.iterator();
                                                                while (true) {
                                                                    Set set = hashSet;
                                                                    if (!it2.hasNext()) {
                                                                        return set;
                                                                    }
                                                                    dtqy dtqyVar = (dtqy) it2.next();
                                                                    for (dtqs dtqsVar : dtqyVar.p) {
                                                                        dubf dubfVar5 = dubfVar4;
                                                                        int iA = dtqw.a(dtqyVar.k);
                                                                        if (iA == 0) {
                                                                            iA = 1;
                                                                        }
                                                                        Context context = dubfVar5.a;
                                                                        dtvq dtvqVar = dubfVar5.h;
                                                                        dtsc dtscVar = (dtsc) dtsd.a.createBuilder();
                                                                        String strE = dutx.e(dtqsVar);
                                                                        int iOrdinal = duiv.a(context, dtvqVar).ordinal();
                                                                        if (iOrdinal == 0) {
                                                                            String str2 = dtqsVar.d;
                                                                            dtscVar.copyOnWrite();
                                                                            dtsd dtsdVar = (dtsd) dtscVar.instance;
                                                                            str2.getClass();
                                                                            dtsdVar.b = 1 | dtsdVar.b;
                                                                            dtsdVar.c = str2;
                                                                            long j = dtqsVar.e;
                                                                            dtscVar.copyOnWrite();
                                                                            dtsd dtsdVar2 = (dtsd) dtscVar.instance;
                                                                            dtsdVar2.b = 2 | dtsdVar2.b;
                                                                            dtsdVar2.d = j;
                                                                            dtscVar.copyOnWrite();
                                                                            dtsd dtsdVar3 = (dtsd) dtscVar.instance;
                                                                            strE.getClass();
                                                                            dtsdVar3.b |= 4;
                                                                            dtsdVar3.e = strE;
                                                                            dtscVar.copyOnWrite();
                                                                            dtsd dtsdVar4 = (dtsd) dtscVar.instance;
                                                                            dtsdVar4.f = iA - 1;
                                                                            dtsdVar4.b |= 8;
                                                                        } else if (iOrdinal == 1) {
                                                                            String str3 = dtqsVar.d;
                                                                            dtscVar.copyOnWrite();
                                                                            dtsd dtsdVar5 = (dtsd) dtscVar.instance;
                                                                            str3.getClass();
                                                                            dtsdVar5.b = 1 | dtsdVar5.b;
                                                                            dtsdVar5.c = str3;
                                                                            long j2 = dtqsVar.e;
                                                                            dtscVar.copyOnWrite();
                                                                            dtsd dtsdVar6 = (dtsd) dtscVar.instance;
                                                                            dtsdVar6.b |= 2;
                                                                            dtsdVar6.d = j2;
                                                                            dtscVar.copyOnWrite();
                                                                            dtsd dtsdVar7 = (dtsd) dtscVar.instance;
                                                                            strE.getClass();
                                                                            dtsdVar7.b |= 4;
                                                                            dtsdVar7.e = strE;
                                                                            dtscVar.copyOnWrite();
                                                                            dtsd dtsdVar8 = (dtsd) dtscVar.instance;
                                                                            dtsdVar8.f = iA - 1;
                                                                            dtsdVar8.b |= 8;
                                                                            if ((dtqsVar.b & 32) != 0) {
                                                                                exyx exyxVar = dtqsVar.h;
                                                                                if (exyxVar == null) {
                                                                                    exyxVar = exyx.a;
                                                                                }
                                                                                dtscVar.copyOnWrite();
                                                                                dtsd dtsdVar9 = (dtsd) dtscVar.instance;
                                                                                exyxVar.getClass();
                                                                                dtsdVar9.g = exyxVar;
                                                                                dtsdVar9.b |= 16;
                                                                            }
                                                                        } else if (iOrdinal == 2) {
                                                                            dtscVar.copyOnWrite();
                                                                            dtsd dtsdVar10 = (dtsd) dtscVar.instance;
                                                                            strE.getClass();
                                                                            dtsdVar10.b |= 4;
                                                                            dtsdVar10.e = strE;
                                                                            dtscVar.copyOnWrite();
                                                                            dtsd dtsdVar11 = (dtsd) dtscVar.instance;
                                                                            dtsdVar11.f = iA - 1;
                                                                            dtsdVar11.b |= 8;
                                                                        }
                                                                        set.add((dtsd) dtscVar.build());
                                                                    }
                                                                }
                                                            }
                                                        }, dubfVar4.i);
                                                    }
                                                };
                                                Executor executor3 = dubfVar3.i;
                                                return eika.k(eika.k(listenableFutureC3, eoozVar3, executor3), new eooz() { // from class: duas
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // defpackage.eooz
                                                    public final ListenableFuture a(Object obj4) {
                                                        final dubf dubfVar4 = dubfVar3;
                                                        final Set set = (Set) obj4;
                                                        return eika.k(dubfVar4.d.c(), new eooz() { // from class: duaq
                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                            @Override // defpackage.eooz
                                                            public final ListenableFuture a(Object obj5) {
                                                                final dubf dubfVar5;
                                                                final ArrayList arrayList2 = new ArrayList();
                                                                final ArrayList arrayList3 = new ArrayList();
                                                                final AtomicInteger atomicInteger = new AtomicInteger(0);
                                                                ArrayList arrayList4 = new ArrayList();
                                                                Iterator it = ((List) obj5).iterator();
                                                                while (true) {
                                                                    dubfVar5 = dubfVar4;
                                                                    if (!it.hasNext()) {
                                                                        break;
                                                                    }
                                                                    Set set2 = set;
                                                                    final dtsd dtsdVar = (dtsd) it.next();
                                                                    if (set2.contains(dtsdVar)) {
                                                                        arrayList4.add(eika.j(dubfVar5.c.e(dtsdVar), new ejvr() { // from class: dubc
                                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                            @Override // defpackage.ejvr
                                                                            public final Object apply(Object obj6) {
                                                                                Uri uri = (Uri) obj6;
                                                                                if (uri == null) {
                                                                                    return null;
                                                                                }
                                                                                arrayList2.add(uri);
                                                                                return null;
                                                                            }
                                                                        }, dubfVar5.i));
                                                                    } else {
                                                                        arrayList4.add(eika.k(dubfVar5.d.e(dtsdVar), new eooz() { // from class: dubb
                                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                            @Override // defpackage.eooz
                                                                            public final ListenableFuture a(Object obj6) {
                                                                                final dubf dubfVar6 = dubfVar5;
                                                                                dtsh dtshVar = (dtsh) obj6;
                                                                                if (dtshVar != null && dtshVar.e) {
                                                                                    arrayList3.add(duto.c(dubfVar6.a, dtshVar.g));
                                                                                }
                                                                                final AtomicInteger atomicInteger2 = atomicInteger;
                                                                                final dtsd dtsdVar2 = dtsdVar;
                                                                                final dunz dunzVar = dubfVar6.c;
                                                                                return eika.j(eika.k(dunzVar.c.e(dtsdVar2), new eooz() { // from class: dumy
                                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                    @Override // defpackage.eooz
                                                                                    public final ListenableFuture a(Object obj7) {
                                                                                        final dtsd dtsdVar3 = dtsdVar2;
                                                                                        dtsh dtshVar2 = (dtsh) obj7;
                                                                                        if (dtshVar2 == null) {
                                                                                            durt.h("%s: No file entry with key %s", "SharedFileManager", dtsdVar3);
                                                                                            return eork.i(false);
                                                                                        }
                                                                                        dunz dunzVar2 = dunzVar;
                                                                                        int iA = dtqw.a(dtsdVar3.f);
                                                                                        if (iA == 0) {
                                                                                            iA = 1;
                                                                                        }
                                                                                        Uri uriE = duto.e(dunzVar2.a, iA, dtshVar2.c, dtsdVar3.e, dunzVar2.b, dunzVar2.k, false);
                                                                                        if (uriE != null) {
                                                                                            dunzVar2.d.f(dtsdVar3.e, uriE);
                                                                                        }
                                                                                        return eika.k(dunzVar2.c.g(dtsdVar3), new eooz() { // from class: dung
                                                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                            @Override // defpackage.eooz
                                                                                            public final ListenableFuture a(Object obj8) {
                                                                                                if (((Boolean) obj8).booleanValue()) {
                                                                                                    return eork.i(true);
                                                                                                }
                                                                                                durt.h("%s: Unable to modify file subscription for key %s", "SharedFileManager", dtsdVar3);
                                                                                                return eork.i(false);
                                                                                            }
                                                                                        }, dunzVar2.l);
                                                                                    }
                                                                                }, dunzVar.l), new ejvr() { // from class: duba
                                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                    @Override // defpackage.ejvr
                                                                                    public final Object apply(Object obj7) {
                                                                                        if (((Boolean) obj7).booleanValue()) {
                                                                                            atomicInteger2.getAndIncrement();
                                                                                            return null;
                                                                                        }
                                                                                        dtsd dtsdVar3 = dtsdVar2;
                                                                                        dubfVar6.e.l(1036);
                                                                                        durt.h("%s: Unsubscribe from file %s failed!", "ExpirationHandler", dtsdVar3);
                                                                                        return null;
                                                                                    }
                                                                                }, dubfVar6.i);
                                                                            }
                                                                        }, dubfVar5.i));
                                                                    }
                                                                }
                                                                if (dubfVar5.j.I()) {
                                                                    final ArrayList arrayList5 = new ArrayList();
                                                                    ListenableFuture listenableFutureC4 = dubfVar5.b.c();
                                                                    ejvr ejvrVar = new ejvr() { // from class: duay
                                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                        @Override // defpackage.ejvr
                                                                        public final Object apply(Object obj6) {
                                                                            Iterator it2 = ((List) obj6).iterator();
                                                                            while (true) {
                                                                                List list = arrayList5;
                                                                                if (!it2.hasNext()) {
                                                                                    return list;
                                                                                }
                                                                                dtqy dtqyVarA = ((duon) it2.next()).a();
                                                                                if (dutx.j(dtqyVarA)) {
                                                                                    Iterator<E> it3 = dtqyVarA.p.iterator();
                                                                                    while (it3.hasNext()) {
                                                                                        dubf dubfVar6 = dubfVar5;
                                                                                        list.add(dutx.b(dutx.c(dubfVar6.a, dubfVar6.g, dtqyVarA), (dtqs) it3.next()));
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    };
                                                                    Executor executor4 = dubfVar5.i;
                                                                    arrayList4.add(eika.j(eika.j(listenableFutureC4, ejvrVar, executor4), new ejvr() { // from class: dubd
                                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                        @Override // defpackage.ejvr
                                                                        public final Object apply(Object obj6) {
                                                                            arrayList2.addAll((List) obj6);
                                                                            return null;
                                                                        }
                                                                    }, executor4));
                                                                } else {
                                                                    arrayList2.add(duto.b(dubfVar5.a, dubfVar5.g));
                                                                }
                                                                return dvat.a(arrayList4).a(new Callable() { // from class: dube
                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                    @Override // java.util.concurrent.Callable
                                                                    public final Object call() {
                                                                        dubf dubfVar6 = dubfVar5;
                                                                        AtomicInteger atomicInteger2 = atomicInteger;
                                                                        if (atomicInteger2.get() > 0) {
                                                                            dubfVar6.e.n(4, atomicInteger2.get());
                                                                        }
                                                                        List list = arrayList3;
                                                                        Uri uriA = duto.a(dubfVar6.a, dubfVar6.g);
                                                                        Iterator it2 = list.iterator();
                                                                        int i3 = 0;
                                                                        while (it2.hasNext()) {
                                                                            try {
                                                                                dubfVar6.f.f((Uri) it2.next());
                                                                                i3++;
                                                                                dubfVar6.e.l(1086);
                                                                            } catch (IOException e2) {
                                                                                dubfVar6.e.l(1076);
                                                                                durt.k(e2, "%s: Failed to release unaccounted file!", "ExpirationHandler");
                                                                            }
                                                                        }
                                                                        List list2 = arrayList2;
                                                                        durt.c("%s: Total %d unaccounted file released. ", "ExpirationHandler", Integer.valueOf(i3));
                                                                        int iA = dubfVar6.a(uriA, list2);
                                                                        durt.c("%s: Total %d unaccounted file deleted. ", "ExpirationHandler", Integer.valueOf(iA));
                                                                        if (iA > 0) {
                                                                            dubfVar6.e.n(5, iA);
                                                                        }
                                                                        if (i3 <= 0) {
                                                                            return null;
                                                                        }
                                                                        dubfVar6.e.n(8, i3);
                                                                        return null;
                                                                    }
                                                                }, dubfVar5.i);
                                                            }
                                                        }, dubfVar4.i);
                                                    }
                                                }, executor3);
                                            }
                                        }, executor2);
                                    }
                                }, executor));
                                dukuVar3.c.l(1053);
                            }
                            final durp durpVar = dukuVar3.k;
                            final int iIntValue = num.intValue();
                            arrayList.add(durpVar.c.a(new eooy() { // from class: duro
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.eooy
                                public final ListenableFuture a() {
                                    final durp durpVar2 = durpVar;
                                    final int i3 = iIntValue;
                                    return eika.k(durpVar2.b.c(), new eooz() { // from class: durl
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.eooz
                                        public final ListenableFuture a(Object obj2) {
                                            ListenableFuture listenableFutureJ;
                                            ArrayList arrayList2 = new ArrayList();
                                            for (duon duonVar : (List) obj2) {
                                                dtrw dtrwVarB = duonVar.b();
                                                dtqy dtqyVarA = duonVar.a();
                                                eoiq eoiqVar = (eoiq) eoir.a.createBuilder();
                                                String str2 = dtrwVarB.c;
                                                eoiqVar.copyOnWrite();
                                                eoir eoirVar = (eoir) eoiqVar.instance;
                                                str2.getClass();
                                                eoirVar.b |= 1;
                                                eoirVar.c = str2;
                                                String str3 = dtrwVarB.d;
                                                eoiqVar.copyOnWrite();
                                                eoir eoirVar2 = (eoir) eoiqVar.instance;
                                                str3.getClass();
                                                eoirVar2.b |= 4;
                                                eoirVar2.e = str3;
                                                int i4 = dtqyVarA.f;
                                                eoiqVar.copyOnWrite();
                                                eoir eoirVar3 = (eoir) eoiqVar.instance;
                                                eoirVar3.b |= 2;
                                                eoirVar3.d = i4;
                                                int size = dtqyVarA.p.size();
                                                eoiqVar.copyOnWrite();
                                                eoir eoirVar4 = (eoir) eoiqVar.instance;
                                                eoirVar4.b |= 8;
                                                eoirVar4.f = size;
                                                Iterator<E> it = dtqyVarA.p.iterator();
                                                int i5 = 0;
                                                while (it.hasNext()) {
                                                    if (dutx.i((dtqs) it.next())) {
                                                        i5++;
                                                    }
                                                }
                                                int i6 = i3;
                                                eoiqVar.copyOnWrite();
                                                eoir eoirVar5 = (eoir) eoiqVar.instance;
                                                eoirVar5.b |= 16;
                                                eoirVar5.g = i5;
                                                boolean z = !dtrwVarB.e.isEmpty();
                                                eoiqVar.copyOnWrite();
                                                eoir eoirVar6 = (eoir) eoiqVar.instance;
                                                eoirVar6.b |= 32;
                                                eoirVar6.h = z;
                                                long j = dtqyVarA.t;
                                                eoiqVar.copyOnWrite();
                                                eoir eoirVar7 = (eoir) eoiqVar.instance;
                                                eoirVar7.b |= 64;
                                                eoirVar7.i = j;
                                                String str4 = dtqyVarA.u;
                                                eoiqVar.copyOnWrite();
                                                eoir eoirVar8 = (eoir) eoiqVar.instance;
                                                str4.getClass();
                                                eoirVar8.b |= 128;
                                                eoirVar8.j = str4;
                                                final eoir eoirVar9 = (eoir) eoiqVar.build();
                                                final eojg eojgVar = (eojg) eojh.a.createBuilder();
                                                eojgVar.copyOnWrite();
                                                eojh eojhVar = (eojh) eojgVar.instance;
                                                eojhVar.b |= 8;
                                                eojhVar.f = i6;
                                                dtqu dtquVar = dtqyVarA.c;
                                                if (dtquVar == null) {
                                                    dtquVar = dtqu.a;
                                                }
                                                if ((dtquVar.b & 2) != 0) {
                                                    dtqu dtquVar2 = dtqyVarA.c;
                                                    if (dtquVar2 == null) {
                                                        dtquVar2 = dtqu.a;
                                                    }
                                                    long j2 = dtquVar2.d / 1000;
                                                    eojgVar.copyOnWrite();
                                                    eojh eojhVar2 = (eojh) eojgVar.instance;
                                                    eojhVar2.b |= 2;
                                                    eojhVar2.d = j2;
                                                } else {
                                                    eojgVar.copyOnWrite();
                                                    eojh eojhVar3 = (eojh) eojgVar.instance;
                                                    eojhVar3.b |= 2;
                                                    eojhVar3.d = -1L;
                                                }
                                                durp durpVar3 = durpVar2;
                                                if (dtrwVarB.f) {
                                                    eojgVar.copyOnWrite();
                                                    eojh eojhVar4 = (eojh) eojgVar.instance;
                                                    eojhVar4.c = eoku.a(3);
                                                    eojhVar4.b |= 1;
                                                    dtqu dtquVar3 = dtqyVarA.c;
                                                    if (((dtquVar3 == null ? dtqu.a : dtquVar3).b & 4) != 0) {
                                                        if (dtquVar3 == null) {
                                                            dtquVar3 = dtqu.a;
                                                        }
                                                        long j3 = dtquVar3.e / 1000;
                                                        eojgVar.copyOnWrite();
                                                        eojh eojhVar5 = (eojh) eojgVar.instance;
                                                        eojhVar5.b |= 4;
                                                        eojhVar5.e = j3;
                                                    } else {
                                                        eojgVar.copyOnWrite();
                                                        eojh eojhVar6 = (eojh) eojgVar.instance;
                                                        eojhVar6.b |= 4;
                                                        eojhVar6.e = -1L;
                                                    }
                                                    listenableFutureJ = eork.i((eojh) eojgVar.build());
                                                } else {
                                                    eojgVar.copyOnWrite();
                                                    eojh eojhVar7 = (eojh) eojgVar.instance;
                                                    eojhVar7.b |= 4;
                                                    eojhVar7.e = -1L;
                                                    listenableFutureJ = eika.j(durpVar3.a.h(dtqyVarA), new ejvr() { // from class: durn
                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        @Override // defpackage.ejvr
                                                        public final Object apply(Object obj3) {
                                                            eojg eojgVar2 = eojgVar;
                                                            dugq dugqVar = (dugq) obj3;
                                                            if (dugqVar == dugq.DOWNLOADED || dugqVar == dugq.PENDING) {
                                                                eojgVar2.copyOnWrite();
                                                                eojh eojhVar8 = (eojh) eojgVar2.instance;
                                                                eojh eojhVar9 = eojh.a;
                                                                eojhVar8.c = eoku.a(4);
                                                                eojhVar8.b |= 1;
                                                            } else {
                                                                eojgVar2.copyOnWrite();
                                                                eojh eojhVar10 = (eojh) eojgVar2.instance;
                                                                eojh eojhVar11 = eojh.a;
                                                                eojhVar10.c = eoku.a(5);
                                                                eojhVar10.b |= 1;
                                                            }
                                                            return (eojh) eojgVar2.build();
                                                        }
                                                    }, durpVar3.d);
                                                }
                                                arrayList2.add(eika.j(listenableFutureJ, new ejvr() { // from class: durm
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // defpackage.ejvr
                                                    public final Object apply(Object obj3) {
                                                        return new durh((eojh) obj3, eoirVar9);
                                                    }
                                                }, durpVar3.d));
                                            }
                                            return eork.e(arrayList2);
                                        }
                                    }, durpVar2.d);
                                }
                            }));
                            final dutj dutjVar = dukuVar3.j;
                            final int iIntValue2 = num.intValue();
                            arrayList.add(dutjVar.d.d(new eooy() { // from class: dutb
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.eooy
                                public final ListenableFuture a() {
                                    final dutj dutjVar2 = dutjVar;
                                    dvaq dvaqVarE = dvaq.e(dutjVar2.a.c());
                                    final int i3 = iIntValue2;
                                    return dvaqVarE.g(new eooz() { // from class: duth
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.eooz
                                        public final ListenableFuture a(Object obj2) {
                                            final dutj dutjVar3 = dutjVar2;
                                            final List list = (List) obj2;
                                            final int i4 = i3;
                                            return eika.k(dutjVar3.a.e(), new eooz() { // from class: dutc
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // defpackage.eooz
                                                public final ListenableFuture a(Object obj3) {
                                                    Set setB;
                                                    List<dtqy> list2 = (List) obj3;
                                                    ArrayList arrayList2 = new ArrayList();
                                                    Iterator it = list.iterator();
                                                    while (it.hasNext()) {
                                                        arrayList2.add((duon) it.next());
                                                    }
                                                    for (dtqy dtqyVar : list2) {
                                                        dtrv dtrvVar = (dtrv) dtrw.a.createBuilder();
                                                        String str2 = dtqyVar.d;
                                                        dtrvVar.copyOnWrite();
                                                        dtrw dtrwVar = (dtrw) dtrvVar.instance;
                                                        str2.getClass();
                                                        dtrwVar.b = 1 | dtrwVar.b;
                                                        dtrwVar.c = str2;
                                                        if (dtqyVar.e.isEmpty()) {
                                                            dtrvVar.copyOnWrite();
                                                            dtrw dtrwVar2 = (dtrw) dtrvVar.instance;
                                                            dtrwVar2.b |= 2;
                                                            dtrwVar2.d = "com.google.android.gms";
                                                        } else {
                                                            String str3 = dtqyVar.e;
                                                            dtrvVar.copyOnWrite();
                                                            dtrw dtrwVar3 = (dtrw) dtrvVar.instance;
                                                            str3.getClass();
                                                            dtrwVar3.b |= 2;
                                                            dtrwVar3.d = str3;
                                                        }
                                                        arrayList2.add(new duol((dtrw) dtrvVar.build(), dtqyVar));
                                                    }
                                                    final HashMap map = new HashMap();
                                                    HashMap map2 = new HashMap();
                                                    HashMap map3 = new HashMap();
                                                    final HashMap map4 = new HashMap();
                                                    final HashSet hashSet = new HashSet();
                                                    final AtomicLong atomicLong = new AtomicLong(0L);
                                                    ArrayList arrayList3 = new ArrayList();
                                                    int size = arrayList2.size();
                                                    int i5 = 0;
                                                    while (true) {
                                                        final dutj dutjVar4 = dutjVar3;
                                                        if (i5 >= size) {
                                                            final int i6 = i4;
                                                            return dvat.a(arrayList3).a(new Callable() { // from class: dute
                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                @Override // java.util.concurrent.Callable
                                                                public final Object call() {
                                                                    eojy eojyVar = (eojy) eojz.a.createBuilder();
                                                                    Map map5 = map;
                                                                    dutj dutjVar5 = dutjVar4;
                                                                    for (String str4 : map5.keySet()) {
                                                                        Map map6 = map4;
                                                                        duti dutiVar = (duti) map5.get(str4);
                                                                        List listI = ejxk.d("|").i(str4);
                                                                        eoiq eoiqVar = (eoiq) eoir.a.createBuilder();
                                                                        String str5 = (String) listI.get(0);
                                                                        eoiqVar.copyOnWrite();
                                                                        eoir eoirVar = (eoir) eoiqVar.instance;
                                                                        str5.getClass();
                                                                        eoirVar.b |= 1;
                                                                        eoirVar.c = str5;
                                                                        String str6 = (String) listI.get(1);
                                                                        eoiqVar.copyOnWrite();
                                                                        eoir eoirVar2 = (eoir) eoiqVar.instance;
                                                                        str6.getClass();
                                                                        eoirVar2.b |= 4;
                                                                        eoirVar2.e = str6;
                                                                        int i7 = dutiVar.e;
                                                                        eoiqVar.copyOnWrite();
                                                                        eoir eoirVar3 = (eoir) eoiqVar.instance;
                                                                        eoirVar3.b |= 8;
                                                                        eoirVar3.f = i7;
                                                                        int i8 = dutiVar.f;
                                                                        eoiqVar.copyOnWrite();
                                                                        eoir eoirVar4 = (eoir) eoiqVar.instance;
                                                                        eoirVar4.b |= 16;
                                                                        eoirVar4.g = i8;
                                                                        dtqy dtqyVar2 = (dtqy) map6.get(str4);
                                                                        if (dtqyVar2 == null) {
                                                                            eoiqVar.copyOnWrite();
                                                                            eoir eoirVar5 = (eoir) eoiqVar.instance;
                                                                            eoirVar5.b |= 2;
                                                                            eoirVar5.d = -1;
                                                                        } else {
                                                                            int i9 = dtqyVar2.f;
                                                                            eoiqVar.copyOnWrite();
                                                                            eoir eoirVar6 = (eoir) eoiqVar.instance;
                                                                            eoirVar6.b |= 2;
                                                                            eoirVar6.d = i9;
                                                                            long j = dtqyVar2.t;
                                                                            eoiqVar.copyOnWrite();
                                                                            eoir eoirVar7 = (eoir) eoiqVar.instance;
                                                                            eoirVar7.b |= 64;
                                                                            eoirVar7.i = j;
                                                                            String str7 = dtqyVar2.u;
                                                                            eoiqVar.copyOnWrite();
                                                                            eoir eoirVar8 = (eoir) eoiqVar.instance;
                                                                            str7.getClass();
                                                                            eoirVar8.b |= 128;
                                                                            eoirVar8.j = str7;
                                                                        }
                                                                        eoir eoirVar9 = (eoir) eoiqVar.build();
                                                                        eojyVar.copyOnWrite();
                                                                        eojz eojzVar = (eojz) eojyVar.instance;
                                                                        eoirVar9.getClass();
                                                                        evtg evtgVar = eojzVar.c;
                                                                        if (!evtgVar.c()) {
                                                                            eojzVar.c = evsn.mutableCopy(evtgVar);
                                                                        }
                                                                        eojzVar.c.add(eoirVar9);
                                                                        long j2 = dutiVar.a;
                                                                        eojyVar.copyOnWrite();
                                                                        eojz eojzVar2 = (eojz) eojyVar.instance;
                                                                        evta evtaVar = eojzVar2.d;
                                                                        if (!evtaVar.c()) {
                                                                            eojzVar2.d = evsn.mutableCopy(evtaVar);
                                                                        }
                                                                        eojzVar2.d.g(j2);
                                                                        long j3 = dutiVar.b;
                                                                        eojyVar.copyOnWrite();
                                                                        eojz eojzVar3 = (eojz) eojyVar.instance;
                                                                        evta evtaVar2 = eojzVar3.e;
                                                                        if (!evtaVar2.c()) {
                                                                            eojzVar3.e = evsn.mutableCopy(evtaVar2);
                                                                        }
                                                                        eojzVar3.e.g(j3);
                                                                        long j4 = dutiVar.c;
                                                                        eojyVar.copyOnWrite();
                                                                        eojz eojzVar4 = (eojz) eojyVar.instance;
                                                                        evta evtaVar3 = eojzVar4.f;
                                                                        if (!evtaVar3.c()) {
                                                                            eojzVar4.f = evsn.mutableCopy(evtaVar3);
                                                                        }
                                                                        eojzVar4.f.g(j4);
                                                                        long j5 = dutiVar.d;
                                                                        eojyVar.copyOnWrite();
                                                                        eojz eojzVar5 = (eojz) eojyVar.instance;
                                                                        evta evtaVar4 = eojzVar5.g;
                                                                        if (!evtaVar4.c()) {
                                                                            eojzVar5.g = evsn.mutableCopy(evtaVar4);
                                                                        }
                                                                        eojzVar5.g.g(j5);
                                                                    }
                                                                    long j6 = atomicLong.get();
                                                                    eojyVar.copyOnWrite();
                                                                    eojz eojzVar6 = (eojz) eojyVar.instance;
                                                                    eojzVar6.b |= 1;
                                                                    eojzVar6.h = j6;
                                                                    long jLongValue = 0;
                                                                    try {
                                                                        Uri uriA = duto.a(dutjVar5.e, dutjVar5.g);
                                                                        ecev ecevVar = dutjVar5.c;
                                                                        if (ecevVar.h(uriA)) {
                                                                            jLongValue = ((Long) ecevVar.c(uriA, new echj())).longValue();
                                                                        }
                                                                    } catch (IOException e2) {
                                                                        durt.k(e2, "%s: Failed to call Mobstore to compute MDD Directory bytes used!", "StorageLogger");
                                                                        dutjVar5.f.a();
                                                                    }
                                                                    int i10 = i6;
                                                                    eojyVar.copyOnWrite();
                                                                    eojz eojzVar7 = (eojz) eojyVar.instance;
                                                                    eojzVar7.b |= 2;
                                                                    eojzVar7.i = jLongValue;
                                                                    eojyVar.copyOnWrite();
                                                                    eojz eojzVar8 = (eojz) eojyVar.instance;
                                                                    eojzVar8.b |= 4;
                                                                    eojzVar8.j = i10;
                                                                    return (eojz) eojyVar.build();
                                                                }
                                                            }, dutjVar4.h);
                                                        }
                                                        final duon duonVar = (duon) arrayList2.get(i5);
                                                        final Set setB2 = dutj.b(map2, dutj.a(duonVar.b()));
                                                        String strA = dutj.a(duonVar.b());
                                                        duti dutiVar = (duti) map.get(strA);
                                                        if (dutiVar == null) {
                                                            map.put(strA, new duti());
                                                            dutiVar = (duti) map.get(strA);
                                                        }
                                                        final duti dutiVar2 = dutiVar;
                                                        if (duonVar.b().f) {
                                                            setB = dutj.b(map3, dutj.a(duonVar.b()));
                                                            map4.put(dutj.a(duonVar.b()), duonVar.a());
                                                        } else {
                                                            setB = null;
                                                        }
                                                        final Set set = setB;
                                                        int size2 = duonVar.a().p.size();
                                                        for (dtqs dtqsVar : duonVar.a().p) {
                                                            final boolean zI = dutx.i(dtqsVar);
                                                            HashMap map5 = map2;
                                                            int iA = dtqw.a(duonVar.a().k);
                                                            if (iA == 0) {
                                                                iA = 1;
                                                            }
                                                            final dtsd dtsdVarA = duob.a(dtqsVar, iA);
                                                            dvaq dvaqVarE2 = dvaq.e(dutjVar4.b.e(dtsdVarA));
                                                            eooz eoozVar2 = new eooz() { // from class: dutf
                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                @Override // defpackage.eooz
                                                                public final ListenableFuture a(Object obj4) {
                                                                    return eork.i(null);
                                                                }
                                                            };
                                                            ArrayList arrayList4 = arrayList2;
                                                            Executor executor2 = dutjVar4.h;
                                                            dvaq dvaqVarF = dvaqVarE2.d(duoa.class, eoozVar2, executor2).f(new ejvr() { // from class: dutg
                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                @Override // defpackage.ejvr
                                                                public final Object apply(Object obj4) {
                                                                    dutj dutjVar5 = dutjVar4;
                                                                    Uri uri = (Uri) obj4;
                                                                    if (uri != null) {
                                                                        try {
                                                                            return Long.valueOf(dutjVar5.c.a(uri));
                                                                        } catch (IOException e2) {
                                                                            durt.k(e2, "%s: Failed to call mobstore fileSize on uri %s!", "StorageLogger", uri);
                                                                        }
                                                                    }
                                                                    return 0L;
                                                                }
                                                            }, executor2);
                                                            final AtomicLong atomicLong2 = atomicLong;
                                                            arrayList3.add(eika.j(dvaqVarF, new ejvr() { // from class: dutd
                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                @Override // defpackage.ejvr
                                                                public final Object apply(Object obj4) {
                                                                    Set set2 = hashSet;
                                                                    dtsd dtsdVar = dtsdVarA;
                                                                    Long l = (Long) obj4;
                                                                    if (!set2.contains(dtsdVar)) {
                                                                        atomicLong2.getAndAdd(l.longValue());
                                                                        set2.add(dtsdVar);
                                                                    }
                                                                    duti dutiVar3 = dutiVar2;
                                                                    boolean z = zI;
                                                                    Set set3 = setB2;
                                                                    if (!set3.contains(dtsdVar)) {
                                                                        if (z) {
                                                                            dutiVar3.b += l.longValue();
                                                                        }
                                                                        dutiVar3.a += l.longValue();
                                                                        set3.add(dtsdVar);
                                                                    }
                                                                    if (!duonVar.b().f) {
                                                                        return null;
                                                                    }
                                                                    Set set4 = set;
                                                                    set4.getClass();
                                                                    if (set4.contains(dtsdVar)) {
                                                                        return null;
                                                                    }
                                                                    if (z) {
                                                                        dutiVar3.d += l.longValue();
                                                                        dutiVar3.f++;
                                                                    }
                                                                    dutiVar3.c += l.longValue();
                                                                    set4.add(dtsdVar);
                                                                    return null;
                                                                }
                                                            }, executor2));
                                                            dutjVar4 = dutjVar4;
                                                            atomicLong = atomicLong2;
                                                            map2 = map5;
                                                            arrayList2 = arrayList4;
                                                            map3 = map3;
                                                        }
                                                        dutiVar2.e = size2;
                                                        i5++;
                                                    }
                                                }
                                            }, dutjVar3.h);
                                        }
                                    }, dutjVar2.h);
                                }
                            }));
                            dusj dusjVar = dukuVar3.l;
                            if (dusjVar.b.P()) {
                                duru duruVar = dusjVar.c;
                                durk durkVar = dusjVar.a;
                                final ListenableFuture listenableFutureB = duruVar.b();
                                listenableFutureC = durkVar.c(new eooy() { // from class: dush
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.eooy
                                    public final ListenableFuture a() {
                                        return eika.j(listenableFutureB, new ejvr() { // from class: dusi
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.ejvr
                                            public final Object apply(Object obj2) {
                                                eojq eojqVar = (eojq) eojt.a.createBuilder();
                                                long j = 0;
                                                long j2 = 0;
                                                for (dtro dtroVar : (List) obj2) {
                                                    eojr eojrVar = (eojr) eojs.a.createBuilder();
                                                    eoiq eoiqVar = (eoiq) eoir.a.createBuilder();
                                                    dtrw dtrwVar = dtroVar.c;
                                                    if (dtrwVar == null) {
                                                        dtrwVar = dtrw.a;
                                                    }
                                                    String str2 = dtrwVar.d;
                                                    eoiqVar.copyOnWrite();
                                                    eoir eoirVar = (eoir) eoiqVar.instance;
                                                    str2.getClass();
                                                    eoirVar.b |= 4;
                                                    eoirVar.e = str2;
                                                    dtrw dtrwVar2 = dtroVar.c;
                                                    if (dtrwVar2 == null) {
                                                        dtrwVar2 = dtrw.a;
                                                    }
                                                    String str3 = dtrwVar2.c;
                                                    eoiqVar.copyOnWrite();
                                                    eoir eoirVar2 = (eoir) eoiqVar.instance;
                                                    str3.getClass();
                                                    eoirVar2.b |= 1;
                                                    eoirVar2.c = str3;
                                                    int i3 = dtroVar.f;
                                                    eoiqVar.copyOnWrite();
                                                    eoir eoirVar3 = (eoir) eoiqVar.instance;
                                                    eoirVar3.b |= 2;
                                                    eoirVar3.d = i3;
                                                    long j3 = dtroVar.d;
                                                    eoiqVar.copyOnWrite();
                                                    eoir eoirVar4 = (eoir) eoiqVar.instance;
                                                    eoirVar4.b |= 64;
                                                    eoirVar4.i = j3;
                                                    String str4 = dtroVar.e;
                                                    eoiqVar.copyOnWrite();
                                                    eoir eoirVar5 = (eoir) eoiqVar.instance;
                                                    str4.getClass();
                                                    eoirVar5.b |= 128;
                                                    eoirVar5.j = str4;
                                                    eoir eoirVar6 = (eoir) eoiqVar.build();
                                                    eojrVar.copyOnWrite();
                                                    eojs eojsVar = (eojs) eojrVar.instance;
                                                    eoirVar6.getClass();
                                                    eojsVar.c = eoirVar6;
                                                    eojsVar.b |= 1;
                                                    long j4 = dtroVar.h;
                                                    eojrVar.copyOnWrite();
                                                    eojs eojsVar2 = (eojs) eojrVar.instance;
                                                    eojsVar2.b |= 2;
                                                    eojsVar2.d = j4;
                                                    long j5 = dtroVar.g;
                                                    eojrVar.copyOnWrite();
                                                    eojs eojsVar3 = (eojs) eojrVar.instance;
                                                    eojsVar3.b |= 4;
                                                    eojsVar3.e = j5;
                                                    eojqVar.copyOnWrite();
                                                    eojt eojtVar = (eojt) eojqVar.instance;
                                                    eojs eojsVar4 = (eojs) eojrVar.build();
                                                    eojsVar4.getClass();
                                                    evtg evtgVar = eojtVar.c;
                                                    if (!evtgVar.c()) {
                                                        eojtVar.c = evsn.mutableCopy(evtgVar);
                                                    }
                                                    eojtVar.c.add(eojsVar4);
                                                    j += dtroVar.h;
                                                    j2 += dtroVar.g;
                                                }
                                                eojqVar.copyOnWrite();
                                                eojt eojtVar2 = (eojt) eojqVar.instance;
                                                eojtVar2.b |= 1;
                                                eojtVar2.d = j;
                                                eojqVar.copyOnWrite();
                                                eojt eojtVar3 = (eojt) eojqVar.instance;
                                                eojtVar3.b |= 2;
                                                eojtVar3.e = j2;
                                                return (eojt) eojqVar.build();
                                            }
                                        }, eoqg.a);
                                    }
                                });
                            } else {
                                listenableFutureC = eorv.a;
                            }
                            arrayList.add(listenableFutureC);
                            if (dukuVar3.o.g()) {
                                final dugr dugrVar5 = dukuVar3.d;
                                arrayList.add(dugrVar5.r(dugrVar5.d.d(), new eooz() { // from class: dufv
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.eooz
                                    public final ListenableFuture a(Object obj2) {
                                        ArrayList arrayList2 = new ArrayList();
                                        Iterator it = ((List) obj2).iterator();
                                        while (true) {
                                            final dugr dugrVar6 = dugrVar5;
                                            if (!it.hasNext()) {
                                                return dvat.a(arrayList2).a(new Callable() { // from class: dugn
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // java.util.concurrent.Callable
                                                    public final Object call() {
                                                        return null;
                                                    }
                                                }, dugrVar6.h);
                                            }
                                            dtrw dtrwVar = (dtrw) it.next();
                                            if (!dtrwVar.f) {
                                                arrayList2.add(dugrVar6.r(dugrVar6.d.g(dtrwVar), new eooz() { // from class: dugd
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // defpackage.eooz
                                                    public final ListenableFuture a(Object obj3) {
                                                        int iA;
                                                        dtqy dtqyVar = (dtqy) obj3;
                                                        return (dtqyVar == null || (iA = dvao.a(dtqyVar.s)) == 0 || iA == 1) ? eork.i(true) : ((dvcz) ((ejxr) dugrVar6.j.c()).get()).b();
                                                    }
                                                }));
                                            }
                                        }
                                    }
                                }));
                            }
                            duuj.a(dukuVar3.b, "gms_icing_mdd_manager_metadata", dukuVar3.m).edit().remove("gms_icing_mdd_manager_ph_config_version").remove("gms_icing_mdd_manager_ph_config_version_timestamp").commit();
                            if (!dtpiVar2.A()) {
                                dugs dugsVar = dukuVar3.e;
                                dvaq dvaqVarE = dvaq.e(dugsVar.c());
                                ejvr ejvrVar = new ejvr() { // from class: dujv
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.ejvr
                                    public final Object apply(Object obj2) {
                                        boolean z = duku.a;
                                        ArrayList arrayList2 = new ArrayList();
                                        for (duon duonVar : (List) obj2) {
                                            dtqu dtquVar = duonVar.a().c;
                                            if (dtquVar == null) {
                                                dtquVar = dtqu.a;
                                            }
                                            if (!dtquVar.h) {
                                                arrayList2.add(duonVar);
                                            }
                                        }
                                        return arrayList2;
                                    }
                                };
                                Executor executor2 = dukuVar3.n;
                                arrayList.add(dvat.b(dvaqVarE.f(ejvrVar, executor2).g(new eooz() { // from class: dujw
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.eooz
                                    public final ListenableFuture a(Object obj2) {
                                        ArrayList arrayList2 = new ArrayList();
                                        for (final duon duonVar : (List) obj2) {
                                            final duku dukuVar4 = dukuVar3;
                                            duonVar.b();
                                            dvaq dvaqVarE2 = dvaq.e(eorv.a);
                                            eooz eoozVar2 = new eooz() { // from class: dukh
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // defpackage.eooz
                                                public final ListenableFuture a(Object obj3) {
                                                    return duku.i(duonVar.a());
                                                }
                                            };
                                            Executor executor3 = dukuVar4.n;
                                            arrayList2.add(dvaqVarE2.g(eoozVar2, executor3).g(new eooz() { // from class: duki
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // defpackage.eooz
                                                public final ListenableFuture a(Object obj3) {
                                                    duon duonVar2 = duonVar;
                                                    dtqy dtqyVarA = duonVar2.a();
                                                    dtqu dtquVar = dtqyVarA.c;
                                                    if (dtquVar == null) {
                                                        dtquVar = dtqu.a;
                                                    }
                                                    duku dukuVar5 = dukuVar4;
                                                    dtqt dtqtVar = (dtqt) dtquVar.toBuilder();
                                                    dtqtVar.copyOnWrite();
                                                    dtqu dtquVar2 = (dtqu) dtqtVar.instance;
                                                    dtquVar2.b |= 32;
                                                    dtquVar2.h = true;
                                                    dtqu dtquVar3 = (dtqu) dtqtVar.build();
                                                    dtqx dtqxVar = (dtqx) dtqyVarA.toBuilder();
                                                    dtqxVar.copyOnWrite();
                                                    dtqy dtqyVar = (dtqy) dtqxVar.instance;
                                                    dtquVar3.getClass();
                                                    dtqyVar.c = dtquVar3;
                                                    dtqyVar.b |= 1;
                                                    return eika.j(dukuVar5.e.l(duonVar2.b(), (dtqy) dtqxVar.build()), new ejvr() { // from class: duja
                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        @Override // defpackage.ejvr
                                                        public final Object apply(Object obj4) {
                                                            boolean z = duku.a;
                                                            return null;
                                                        }
                                                    }, dukuVar5.n);
                                                }
                                            }, executor3));
                                        }
                                        return dvat.a(arrayList2).a(new Callable() { // from class: dukj
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.concurrent.Callable
                                            public final Object call() {
                                                boolean z = duku.a;
                                                return null;
                                            }
                                        }, eoqg.a);
                                    }
                                }, executor2), dvaq.e(dugsVar.e()).f(new ejvr() { // from class: dujx
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.ejvr
                                    public final Object apply(Object obj2) {
                                        final duku dukuVar4 = dukuVar3;
                                        return ekjz.g((List) obj2, new ejvr() { // from class: duiz
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.ejvr
                                            public final Object apply(Object obj3) {
                                                return duku.i((dtqy) obj3);
                                            }
                                        });
                                    }
                                }, executor2).g(new eooz() { // from class: dujy
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.eooz
                                    public final ListenableFuture a(Object obj2) {
                                        boolean z = duku.a;
                                        return dvat.a((List) obj2).a(new Callable() { // from class: dukl
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.concurrent.Callable
                                            public final Object call() {
                                                boolean z2 = duku.a;
                                                return null;
                                            }
                                        }, eoqg.a);
                                    }
                                }, executor2)).a(new Callable() { // from class: dujz
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.concurrent.Callable
                                    public final Object call() {
                                        boolean z = duku.a;
                                        return null;
                                    }
                                }, eoqg.a));
                            }
                            return dvat.a(arrayList).a(new Callable() { // from class: dujs
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.concurrent.Callable
                                public final Object call() {
                                    boolean z = duku.a;
                                    return null;
                                }
                            }, dukuVar3.n);
                        }
                    }, dukuVar2.n);
                }
            }, this.i);
        }
        if (c == 1) {
            return eika.k(r(), eiid.d(new eooz() { // from class: dtsx
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.eooz
                public final ListenableFuture a(Object obj) {
                    durt.b("%s verifyAllPendingGroups", "MDDManager");
                    dtvl dtvlVar = this.a;
                    final duku dukuVar2 = dtvlVar.d;
                    final eooz eoozVar = dtvlVar.l;
                    return eika.k(dukuVar2.h(), new eooz() { // from class: dujb
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.eooz
                        public final ListenableFuture a(Object obj2) {
                            duku dukuVar3 = dukuVar2;
                            if (!dukuVar3.p.U()) {
                                return eorv.a;
                            }
                            final eooz eoozVar2 = eoozVar;
                            dukuVar3.c.l(1032);
                            final dugr dugrVar = dukuVar3.d;
                            return dugrVar.r(dugrVar.d.d(), eiid.d(new eooz() { // from class: dufy
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.eooz
                                public final ListenableFuture a(Object obj3) {
                                    ArrayList arrayList = new ArrayList();
                                    Iterator it = ((List) obj3).iterator();
                                    while (true) {
                                        final dugr dugrVar2 = dugrVar;
                                        if (!it.hasNext()) {
                                            return dvat.a(arrayList).a(new Callable() { // from class: dugk
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // java.util.concurrent.Callable
                                                public final Object call() {
                                                    return null;
                                                }
                                            }, dugrVar2.h);
                                        }
                                        final dtrw dtrwVar = (dtrw) it.next();
                                        if (!dtrwVar.f) {
                                            final eooz eoozVar3 = eoozVar2;
                                            arrayList.add(dugrVar2.r(dugrVar2.g(dtrwVar, false), new eooz() { // from class: dugj
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // defpackage.eooz
                                                public final ListenableFuture a(Object obj4) {
                                                    dtqy dtqyVar = (dtqy) obj4;
                                                    if (dtqyVar == null) {
                                                        return eork.i(dugq.PENDING);
                                                    }
                                                    eooz eoozVar4 = eoozVar3;
                                                    dtrw dtrwVar2 = dtrwVar;
                                                    dugr dugrVar3 = dugrVar2;
                                                    return dugrVar3.t(dtrwVar2, dtqyVar, true, eoozVar4, new duri(dugrVar3.b, 1));
                                                }
                                            }));
                                        }
                                    }
                                }
                            }));
                        }
                    }, dukuVar2.n);
                }
            }), this.i);
        }
        if (c == 2) {
            return w(false);
        }
        if (c == 3) {
            return w(true);
        }
        durt.b("%s: gcm task doesn't belong to MDD", "MobileDataDownload");
        return eork.h(new IllegalArgumentException("Unknown task tag sent to MDD.handleTask() ".concat(str)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r8v0, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.dtsl
    public final ListenableFuture h(final dtqe dtqeVar) {
        dtrv dtrvVar = (dtrv) dtrw.a.createBuilder();
        dtrvVar.copyOnWrite();
        dtrw dtrwVar = (dtrw) dtrvVar.instance;
        int i = 1;
        dtrwVar.b |= 1;
        dtmt dtmtVar = (dtmt) dtqeVar;
        dtrwVar.c = dtmtVar.a;
        String packageName = this.a.getPackageName();
        dtrvVar.copyOnWrite();
        dtrw dtrwVar2 = (dtrw) dtrvVar.instance;
        packageName.getClass();
        dtrwVar2.b |= 2;
        dtrwVar2.d = packageName;
        ejwi ejwiVar = dtmtVar.g;
        if (ejwiVar.g()) {
            String strA = dtvy.a((Account) ejwiVar.c());
            dtrvVar.copyOnWrite();
            dtrw dtrwVar3 = (dtrw) dtrvVar.instance;
            dtrwVar3.b |= 4;
            dtrwVar3.e = strA;
        }
        final dtrw dtrwVar4 = (dtrw) dtrvVar.build();
        ekgb ekgbVar = dtmtVar.e;
        int i2 = ((ekoe) ekgbVar).c;
        final ekfw ekfwVarD = ekgb.d(i2);
        int i3 = 0;
        while (i3 < i2) {
            dtnq dtnqVar = (dtnq) ekgbVar.get(i3);
            dtqp dtqpVar = (dtqp) dtqs.a.createBuilder();
            String str = dtnqVar.c;
            dtqpVar.copyOnWrite();
            dtqs dtqsVar = (dtqs) dtqpVar.instance;
            str.getClass();
            dtqsVar.b |= i;
            dtqsVar.c = str;
            String str2 = dtnqVar.d;
            dtqpVar.copyOnWrite();
            dtqs dtqsVar2 = (dtqs) dtqpVar.instance;
            str2.getClass();
            dtqsVar2.b |= 2;
            dtqsVar2.d = str2;
            long j = dtnqVar.e;
            dtqpVar.copyOnWrite();
            dtqs dtqsVar3 = (dtqs) dtqpVar.instance;
            dtqsVar3.b |= 4;
            dtqsVar3.e = j;
            dtnp dtnpVarB = dtnp.b(dtnqVar.f);
            if (dtnpVarB == null) {
                dtnpVarB = dtnp.DEFAULT;
            }
            int iA = dtqr.a(dtnpVarB.d);
            dtqpVar.copyOnWrite();
            dtqs dtqsVar4 = (dtqs) dtqpVar.instance;
            if (iA == 0) {
                throw null;
            }
            dtqsVar4.f = iA - 1;
            dtqsVar4.b |= 8;
            String str3 = dtnqVar.g;
            dtqpVar.copyOnWrite();
            dtqs dtqsVar5 = (dtqs) dtqpVar.instance;
            str3.getClass();
            dtqsVar5.b |= 16;
            dtqsVar5.g = str3;
            String str4 = dtnqVar.i;
            dtqpVar.copyOnWrite();
            dtqs dtqsVar6 = (dtqs) dtqpVar.instance;
            str4.getClass();
            dtqsVar6.b |= 64;
            dtqsVar6.i = str4;
            long j2 = dtnqVar.j;
            dtqpVar.copyOnWrite();
            dtqs dtqsVar7 = (dtqs) dtqpVar.instance;
            dtqsVar7.b |= 128;
            dtqsVar7.j = j2;
            int iA2 = dtnm.a(dtnqVar.m);
            if (iA2 == 0) {
                iA2 = i;
            }
            dtqpVar.copyOnWrite();
            dtqs dtqsVar8 = (dtqs) dtqpVar.instance;
            int iA3 = dtqo.a(iA2 - 1);
            int i4 = iA3 - 1;
            if (iA3 == 0) {
                throw null;
            }
            dtqsVar8.m = i4;
            dtqsVar8.b |= 512;
            int iA4 = dtnk.a(dtnqVar.n);
            if (iA4 == 0) {
                iA4 = i;
            }
            dtqpVar.copyOnWrite();
            dtqs dtqsVar9 = (dtqs) dtqpVar.instance;
            int iA5 = dtqm.a(iA4 - 1);
            int i5 = iA5 - 1;
            if (iA5 == 0) {
                throw null;
            }
            dtqsVar9.n = i5;
            dtqsVar9.b |= 1024;
            String str5 = dtnqVar.o;
            dtqpVar.copyOnWrite();
            dtqs dtqsVar10 = (dtqs) dtqpVar.instance;
            str5.getClass();
            dtqsVar10.b |= 2048;
            dtqsVar10.o = str5;
            String str6 = dtnqVar.p;
            dtqpVar.copyOnWrite();
            dtqs dtqsVar11 = (dtqs) dtqpVar.instance;
            str6.getClass();
            dtqsVar11.b |= 4096;
            dtqsVar11.p = str6;
            if ((dtnqVar.b & 8192) != 0) {
                evqe evqeVar = dtnqVar.q;
                if (evqeVar == null) {
                    evqeVar = evqe.a;
                }
                dtqpVar.copyOnWrite();
                dtqs dtqsVar12 = (dtqs) dtqpVar.instance;
                evqeVar.getClass();
                dtqsVar12.q = evqeVar;
                dtqsVar12.b |= 8192;
            }
            if ((dtnqVar.b & 32) != 0) {
                exyx exyxVar = dtnqVar.h;
                if (exyxVar == null) {
                    exyxVar = exyx.a;
                }
                dtqpVar.copyOnWrite();
                dtqs dtqsVar13 = (dtqs) dtqpVar.instance;
                exyxVar.getClass();
                dtqsVar13.h = exyxVar;
                dtqsVar13.b |= 32;
            }
            if ((dtnqVar.b & 256) != 0) {
                exyx exyxVar2 = dtnqVar.k;
                if (exyxVar2 == null) {
                    exyxVar2 = exyx.a;
                }
                dtqpVar.copyOnWrite();
                dtqs dtqsVar14 = (dtqs) dtqpVar.instance;
                exyxVar2.getClass();
                dtqsVar14.k = exyxVar2;
                dtqsVar14.b |= 256;
            }
            for (dtnw dtnwVar : dtnqVar.l) {
                dtqz dtqzVar = (dtqz) dtrc.a.createBuilder();
                String str7 = dtnwVar.c;
                dtqzVar.copyOnWrite();
                dtrc dtrcVar = (dtrc) dtqzVar.instance;
                str7.getClass();
                dtrcVar.b |= i;
                dtrcVar.c = str7;
                long j3 = dtnwVar.d;
                dtqzVar.copyOnWrite();
                dtrc dtrcVar2 = (dtrc) dtqzVar.instance;
                int i6 = i;
                dtrcVar2.b |= 2;
                dtrcVar2.d = j3;
                String str8 = dtnwVar.e;
                dtqzVar.copyOnWrite();
                dtrc dtrcVar3 = (dtrc) dtqzVar.instance;
                str8.getClass();
                dtrcVar3.b |= 4;
                dtrcVar3.e = str8;
                int iA6 = dtnv.a(dtnwVar.f);
                if (iA6 == 0) {
                    iA6 = i6;
                }
                dtqzVar.copyOnWrite();
                dtrc dtrcVar4 = (dtrc) dtqzVar.instance;
                int iA7 = dtrb.a(iA6 - 1);
                int i7 = iA7 - 1;
                if (iA7 == 0) {
                    throw null;
                }
                dtrcVar4.f = i7;
                dtrcVar4.b |= 8;
                dtqj dtqjVar = (dtqj) dtqk.a.createBuilder();
                dtni dtniVar = dtnwVar.g;
                if (dtniVar == null) {
                    dtniVar = dtni.a;
                }
                String str9 = dtniVar.b;
                dtqjVar.copyOnWrite();
                dtqk dtqkVar = (dtqk) dtqjVar.instance;
                str9.getClass();
                dtqkVar.b |= 1;
                dtqkVar.c = str9;
                dtqk dtqkVar2 = (dtqk) dtqjVar.build();
                dtqzVar.copyOnWrite();
                dtrc dtrcVar5 = (dtrc) dtqzVar.instance;
                dtqkVar2.getClass();
                dtrcVar5.g = dtqkVar2;
                dtrcVar5.b |= 16;
                dtrc dtrcVar6 = (dtrc) dtqzVar.build();
                dtqpVar.copyOnWrite();
                dtqs dtqsVar15 = (dtqs) dtqpVar.instance;
                dtrcVar6.getClass();
                evtg evtgVar = dtqsVar15.l;
                if (!evtgVar.c()) {
                    dtqsVar15.l = evsn.mutableCopy(evtgVar);
                }
                dtqsVar15.l.add(dtrcVar6);
                i = i6;
            }
            ekfwVarD.h((dtqs) dtqpVar.build());
            i3++;
            i = i;
        }
        return this.p.b(new eooy() { // from class: dtuj
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooy
            public final ListenableFuture a() {
                final ekgb ekgbVarG = ekfwVarD.g();
                final dtrw dtrwVar5 = dtrwVar4;
                durt.d("%s: importFiles %s %s", "MDDManager", dtrwVar5.c, dtrwVar5.d);
                dtmt dtmtVar2 = (dtmt) dtqeVar;
                final long j4 = dtmtVar2.b;
                final String str10 = dtmtVar2.c;
                final ekgp ekgpVar = dtmtVar2.f;
                final ejwi ejwiVar2 = dtmtVar2.d;
                dtvl dtvlVar = this.a;
                final duku dukuVar = dtvlVar.d;
                ListenableFuture listenableFutureH = dukuVar.h();
                final eooz eoozVar = dtvlVar.l;
                return eika.k(listenableFutureH, new eooz() { // from class: duks
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.eooz
                    public final ListenableFuture a(Object obj) throws NoSuchAlgorithmException {
                        final dugr dugrVar = dukuVar.d;
                        final ekgb ekgbVarA = duku.a(ekgbVarG);
                        final duri duriVar = new duri(dugrVar.b, 2);
                        ListenableFuture listenableFutureC = dugrVar.d.c();
                        final dtrw dtrwVar6 = dtrwVar5;
                        final long j5 = j4;
                        final String str11 = str10;
                        final ejwi ejwiVar3 = ejwiVar2;
                        final ListenableFuture listenableFutureR = dugrVar.r(dugrVar.q(listenableFutureC, new ejvr() { // from class: duga
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.ejvr
                            public final Object apply(Object obj2) {
                                ejwi ejwiVarJ;
                                for (duon duonVar : (List) obj2) {
                                    String str12 = str11;
                                    long j6 = j5;
                                    dtrw dtrwVar7 = dtrwVar6;
                                    String str13 = dtrwVar7.e;
                                    dtqy dtqyVarA = duonVar.a();
                                    if (duonVar.b().e.equals(str13)) {
                                        long j7 = dtqyVarA.t;
                                        if (j7 != j6) {
                                            durt.m("%s: verifyGroupPairMatchesIdentifiers failed for group %s due to mismatched buildId: existing = %d, expected = %d", "FileGroupManager", dtqyVarA.d, Long.valueOf(j7), Long.valueOf(j6));
                                        } else if (str12.equals(dtqyVarA.u)) {
                                            if ((dtqyVarA.b & 16) != 0) {
                                                evqe evqeVar2 = dtqyVarA.g;
                                                if (evqeVar2 == null) {
                                                    evqeVar2 = evqe.a;
                                                }
                                                ejwiVarJ = ejwi.j(evqeVar2);
                                            } else {
                                                ejwiVarJ = ejud.a;
                                            }
                                            ejwi ejwiVar4 = ejwiVar3;
                                            if (!ejwiVarJ.equals(ejwiVar4)) {
                                                durt.m("%s: verifyGroupPairMatchesIdentifiers failed for group %s due to mismatched custom property optional: existing = %s, expected = %s", "FileGroupManager", dtqyVarA.d, ejwiVarJ, ejwiVar4);
                                            } else {
                                                if (dtrwVar7.c.equals(duonVar.b().c)) {
                                                    return duonVar;
                                                }
                                                durt.d("%s: getGroupPairById: Group %s matches the given buildId = %d and variantId = %s, but does not match the given group name %s", "FileGroupManager", duonVar.b().c, Long.valueOf(j6), str12, dtrwVar7.c);
                                            }
                                        } else {
                                            durt.m("%s: verifyGroupPairMatchesIdentifiers failed for group %s due to mismatched variantId: existing = %s, expected = %s", "FileGroupManager", dtqyVarA.d, dtqyVarA.u, str12);
                                        }
                                    } else {
                                        durt.l("%s: verifyGroupPairMatchesIdentifiers failed for group %s due to mismatched account", "FileGroupManager", dtqyVarA.d);
                                    }
                                }
                                return null;
                            }
                        }), new eooz() { // from class: duff
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.eooz
                            public final ListenableFuture a(Object obj2) {
                                duon duonVar = (duon) obj2;
                                if (duonVar != null) {
                                    return eork.i(duonVar);
                                }
                                String str12 = str11;
                                long j6 = j5;
                                dtrw dtrwVar7 = dtrwVar6;
                                durt.i("%s: importFiles for group name: %s, buildId: %d, variantId: %s, but no group was found", "FileGroupManager", dtrwVar7.c, Long.valueOf(j6), str12);
                                dtov dtovVarA = dtox.a();
                                dtovVarA.a = dtow.GROUP_NOT_FOUND_ERROR;
                                dtovVarA.b = "file group: " + dtrwVar7.c + " not found! Make sure addFileGroup has been called.";
                                return eork.h(dtovVarA.a());
                            }
                        });
                        dvaq dvaqVarE = dvaq.e(listenableFutureR);
                        eooz eoozVar2 = new eooz() { // from class: dufg
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: E */
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // defpackage.eooz
                            public final ListenableFuture a(Object obj2) {
                                dtqy dtqyVarA = ((duon) obj2).a();
                                dtqx dtqxVar = (dtqx) dtqyVarA.toBuilder();
                                dtqxVar.copyOnWrite();
                                ((dtqy) dtqxVar.instance).p = dtqy.emptyProtobufList();
                                HashMap map = new HashMap();
                                for (dtqs dtqsVar16 : dtqyVarA.p) {
                                    map.put(dtqsVar16.c, dtqsVar16);
                                }
                                ekgb ekgbVar2 = ekgbVarA;
                                int size = ekgbVar2.size();
                                for (int i8 = 0; i8 < size; i8++) {
                                    dtqs dtqsVar17 = (dtqs) ekgbVar2.get(i8);
                                    map.put(dtqsVar17.c, dtqsVar17);
                                }
                                duri duriVar2 = duriVar;
                                dugr dugrVar2 = dugrVar;
                                dtqxVar.a(map.values());
                                final dtqy dtqyVar = (dtqy) dtqxVar.build();
                                duriVar2.b(dtqyVar);
                                return dugrVar2.r(dugrVar2.o(dtqyVar), new eooz() { // from class: dubm
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.eooz
                                    public final ListenableFuture a(Object obj3) {
                                        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                                        dtqy dtqyVar2 = dtqyVar;
                                        if (zBooleanValue) {
                                            return eork.i(dtqyVar2);
                                        }
                                        dtov dtovVarA = dtox.a();
                                        dtovVarA.a = dtow.UNABLE_TO_RESERVE_FILE_ENTRY;
                                        dtovVarA.b = "Failed to reserve new file entries for group: ".concat(String.valueOf(dtqyVar2.d));
                                        return eork.h(dtovVarA.a());
                                    }
                                });
                            }
                        };
                        Executor executor = dugrVar.h;
                        dvaq dvaqVarG = dvaqVarE.g(eoozVar2, executor);
                        final ekgp ekgpVar2 = ekgpVar;
                        final eooz eoozVar3 = eoozVar;
                        return dvaqVarG.g(new eooz() { // from class: dufh
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.eooz
                            public final ListenableFuture a(Object obj2) {
                                final dtqy dtqyVar = (dtqy) obj2;
                                final boolean z = ((duon) eork.q(listenableFutureR)).b().f;
                                final boolean z2 = !z;
                                final ArrayList arrayList = new ArrayList();
                                Iterator<E> it = dtqyVar.p.iterator();
                                while (true) {
                                    final dtrw dtrwVar7 = dtrwVar6;
                                    final dugr dugrVar2 = dugrVar;
                                    if (!it.hasNext()) {
                                        final duri duriVar2 = duriVar;
                                        final eooz eoozVar4 = eoozVar3;
                                        final dtqy dtqyVar2 = dtqyVar;
                                        return dugrVar2.r(dvat.a(arrayList).b(new eooy() { // from class: dubh
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.eooy
                                            public final ListenableFuture a() {
                                                final dugr dugrVar3 = dugrVar2;
                                                final dtrw dtrwVar8 = dtrwVar7;
                                                final dtqy dtqyVar3 = dtqyVar;
                                                final boolean z3 = z2;
                                                final eooz eoozVar5 = eoozVar4;
                                                final duri duriVar3 = duriVar2;
                                                return dugrVar3.l.b(new eooy() { // from class: dubn
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // defpackage.eooy
                                                    public final ListenableFuture a() {
                                                        return dugrVar3.t(dtrwVar8, dtqyVar3, z3, eoozVar5, duriVar3);
                                                    }
                                                }, dugrVar3.h);
                                            }
                                        }, dugrVar2.h), new eooz() { // from class: dudj
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.eooz
                                            public final ListenableFuture a(Object obj3) throws dtmi {
                                                dugq dugqVar = (dugq) obj3;
                                                List list = arrayList;
                                                dtmi.d(list, "Failed to import files, %d attempted", Integer.valueOf(list.size()));
                                                final dugr dugrVar3 = dugrVar2;
                                                dtrw dtrwVar8 = dtrwVar7;
                                                dtqy dtqyVar3 = dtqyVar2;
                                                if (dugqVar != dugq.DOWNLOADED) {
                                                    boolean z3 = z;
                                                    dugs dugsVar = dugrVar3.d;
                                                    dtrv dtrvVar2 = (dtrv) dtrwVar8.toBuilder();
                                                    dtrvVar2.copyOnWrite();
                                                    dtrw dtrwVar9 = (dtrw) dtrvVar2.instance;
                                                    dtrwVar9.b |= 8;
                                                    dtrwVar9.f = z3;
                                                    return dugrVar3.r(dugsVar.l((dtrw) dtrvVar2.build(), dtqyVar3), new eooz() { // from class: dufj
                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        @Override // defpackage.eooz
                                                        public final ListenableFuture a(Object obj4) {
                                                            if (((Boolean) obj4).booleanValue()) {
                                                                return eorv.a;
                                                            }
                                                            dugrVar3.b.l(1036);
                                                            dtov dtovVarA = dtox.a();
                                                            dtovVarA.b = "File Import(s) succeeded, but failed to save MDD state.";
                                                            dtovVarA.a = dtow.UNABLE_TO_UPDATE_GROUP_METADATA_ERROR;
                                                            return eork.h(dtovVarA.a());
                                                        }
                                                    });
                                                }
                                                durk durkVar = dugrVar3.b;
                                                eoiq eoiqVar = (eoiq) eoir.a.createBuilder();
                                                String str12 = dtrwVar8.c;
                                                eoiqVar.copyOnWrite();
                                                eoir eoirVar = (eoir) eoiqVar.instance;
                                                str12.getClass();
                                                eoirVar.b = 1 | eoirVar.b;
                                                eoirVar.c = str12;
                                                String str13 = dtrwVar8.d;
                                                eoiqVar.copyOnWrite();
                                                eoir eoirVar2 = (eoir) eoiqVar.instance;
                                                str13.getClass();
                                                eoirVar2.b |= 4;
                                                eoirVar2.e = str13;
                                                int i8 = dtqyVar3.f;
                                                eoiqVar.copyOnWrite();
                                                eoir eoirVar3 = (eoir) eoiqVar.instance;
                                                eoirVar3.b |= 2;
                                                eoirVar3.d = i8;
                                                long j6 = dtqyVar3.t;
                                                eoiqVar.copyOnWrite();
                                                eoir eoirVar4 = (eoir) eoiqVar.instance;
                                                eoirVar4.b |= 64;
                                                eoirVar4.i = j6;
                                                String str14 = dtqyVar3.u;
                                                eoiqVar.copyOnWrite();
                                                eoir eoirVar5 = (eoir) eoiqVar.instance;
                                                str14.getClass();
                                                eoirVar5.b |= 128;
                                                eoirVar5.j = str14;
                                                durkVar.q(3, (eoir) eoiqVar.build(), 2);
                                                return eorv.a;
                                            }
                                        });
                                    }
                                    final dtqs dtqsVar16 = (dtqs) it.next();
                                    if (dtqsVar16.d.startsWith("inlinefile")) {
                                        int iA8 = dtqw.a(dtqyVar.k);
                                        if (iA8 == 0) {
                                            iA8 = 1;
                                        }
                                        final ekgp ekgpVar3 = ekgpVar2;
                                        final dtsd dtsdVarA = duob.a(dtqsVar16, iA8);
                                        final dtqy dtqyVar3 = dtqyVar;
                                        arrayList.add(dugrVar2.r(dugrVar2.e.d(dtsdVarA), new eooz() { // from class: dugi
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.eooz
                                            public final ListenableFuture a(Object obj3) {
                                                if (((dtru) obj3).equals(dtru.DOWNLOAD_COMPLETE)) {
                                                    return eorv.a;
                                                }
                                                final dtqs dtqsVar17 = dtqsVar16;
                                                Map map = ekgpVar3;
                                                if (!map.containsKey(dtqsVar17.c)) {
                                                    durt.h("%s:Attempt to import file without inline file source. Id = %s", "FileGroupManager", dtqsVar17.c);
                                                    dtov dtovVarA = dtox.a();
                                                    dtovVarA.a = dtow.MISSING_INLINE_FILE_SOURCE;
                                                    return eork.h(dtovVarA.a());
                                                }
                                                dtqy dtqyVar4 = dtqyVar3;
                                                dugr dugrVar3 = dugrVar2;
                                                dtrk dtrkVar = dtqyVar4.n;
                                                if (dtrkVar == null) {
                                                    dtrkVar = dtrk.a;
                                                }
                                                final dtrk dtrkVar2 = dtrkVar;
                                                final dtpg dtpgVar = (dtpg) map.get(dtqsVar17.c);
                                                dtpgVar.getClass();
                                                if (dtqsVar17.d.startsWith("inlinefile")) {
                                                    final dunz dunzVar = dugrVar3.e;
                                                    final dtsd dtsdVar = dtsdVarA;
                                                    final dtrw dtrwVar8 = dtrwVar7;
                                                    return eika.k(dunzVar.c.e(dtsdVar), new eooz() { // from class: dunj
                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        @Override // defpackage.eooz
                                                        public final ListenableFuture a(Object obj4) {
                                                            final dtqs dtqsVar18 = dtqsVar17;
                                                            dtsh dtshVar = (dtsh) obj4;
                                                            if (dtshVar == null) {
                                                                durt.h("%s: Start import called on file that doesn't exist. Id = %s", "SharedFileManager", dtqsVar18.c);
                                                                duoa duoaVar = new duoa();
                                                                dtov dtovVarA2 = dtox.a();
                                                                dtovVarA2.a = dtow.SHARED_FILE_NOT_FOUND_ERROR;
                                                                dtovVarA2.c = duoaVar;
                                                                return eork.h(dtovVarA2.a());
                                                            }
                                                            dtru dtruVarB = dtru.b(dtshVar.d);
                                                            if (dtruVarB == null) {
                                                                dtruVarB = dtru.NONE;
                                                            }
                                                            if (dtruVarB == dtru.DOWNLOAD_COMPLETE) {
                                                                return eorv.a;
                                                            }
                                                            final dtsg dtsgVar = (dtsg) dtshVar.toBuilder();
                                                            final String strB = (dtqsVar18.b & 32) != 0 ? duqq.b(dtshVar.c, dtqsVar18.i) : dtshVar.c;
                                                            final dtpg dtpgVar2 = dtpgVar;
                                                            final dtrk dtrkVar3 = dtrkVar2;
                                                            final dtsd dtsdVar2 = dtsdVar;
                                                            final dtrw dtrwVar9 = dtrwVar8;
                                                            final dunz dunzVar2 = dunzVar;
                                                            ListenableFuture listenableFutureG = dunzVar2.j.g(dtrwVar9);
                                                            eooz eoozVar5 = new eooz() { // from class: dumz
                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                @Override // defpackage.eooz
                                                                public final ListenableFuture a(Object obj5) {
                                                                    dtqy dtqyVar5 = (dtqy) obj5;
                                                                    if (dtqyVar5 == null) {
                                                                        dtqyVar5 = dtqy.a;
                                                                    }
                                                                    return eork.i(dtqyVar5);
                                                                }
                                                            };
                                                            Executor executor2 = dunzVar2.l;
                                                            return eika.k(eika.k(listenableFutureG, eoozVar5, executor2), new eooz() { // from class: dunw
                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                @Override // defpackage.eooz
                                                                public final ListenableFuture a(Object obj5) {
                                                                    dtqy dtqyVar5 = (dtqy) obj5;
                                                                    final int i8 = dtqyVar5.f;
                                                                    final long j6 = dtqyVar5.t;
                                                                    final String str12 = dtqyVar5.u;
                                                                    final dtsd dtsdVar3 = dtsdVar2;
                                                                    int iA9 = dtqw.a(dtsdVar3.f);
                                                                    if (iA9 == 0) {
                                                                        iA9 = 1;
                                                                    }
                                                                    final dtpg dtpgVar3 = dtpgVar2;
                                                                    final dtrk dtrkVar4 = dtrkVar3;
                                                                    final dtqs dtqsVar19 = dtqsVar18;
                                                                    final dtrw dtrwVar10 = dtrwVar9;
                                                                    String str13 = strB;
                                                                    final dtsg dtsgVar2 = dtsgVar;
                                                                    final dunz dunzVar3 = dunzVar2;
                                                                    final ListenableFuture listenableFutureK = dunzVar3.k(iA9, str13, dtqsVar19.g);
                                                                    dvaq dvaqVarE2 = dvaq.e(listenableFutureK);
                                                                    eooz eoozVar6 = new eooz() { // from class: dunb
                                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                        @Override // defpackage.eooz
                                                                        public final ListenableFuture a(Object obj6) {
                                                                            dtsg dtsgVar3 = dtsgVar2;
                                                                            dtru dtruVar = dtru.DOWNLOAD_IN_PROGRESS;
                                                                            dtsgVar3.copyOnWrite();
                                                                            dtsh dtshVar2 = (dtsh) dtsgVar3.instance;
                                                                            dtsh dtshVar3 = dtsh.a;
                                                                            dtshVar2.d = dtruVar.h;
                                                                            dtshVar2.b |= 2;
                                                                            return dunzVar3.c.h(dtsdVar3, (dtsh) dtsgVar3.build());
                                                                        }
                                                                    };
                                                                    Executor executor3 = dunzVar3.l;
                                                                    return dvaqVarE2.g(eoozVar6, executor3).g(new eooz() { // from class: dunm
                                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                        @Override // defpackage.eooz
                                                                        public final ListenableFuture a(Object obj6) {
                                                                            final Uri uri = (Uri) eork.q(listenableFutureK);
                                                                            dtsd dtsdVar4 = dtsdVar3;
                                                                            int iA10 = dtqw.a(dtsdVar4.f);
                                                                            if (iA10 == 0) {
                                                                                iA10 = 1;
                                                                            }
                                                                            int i9 = iA10;
                                                                            dunz dunzVar4 = dunzVar3;
                                                                            final dtpg dtpgVar4 = dtpgVar3;
                                                                            final dtrk dtrkVar5 = dtrkVar4;
                                                                            String str14 = str12;
                                                                            long j7 = j6;
                                                                            int i10 = i8;
                                                                            dtrw dtrwVar11 = dtrwVar10;
                                                                            dtqs dtqsVar20 = dtqsVar19;
                                                                            final duqp duqpVar = new duqp(dunzVar4.c, dunzVar4.e, dtqsVar20, i9, dunzVar4.h, dtrwVar11, i10, j7, str14, dunzVar4.i, dunzVar4.l);
                                                                            final String str15 = dtsdVar4.e;
                                                                            final dure dureVar = dunzVar4.d;
                                                                            final String str16 = dtqsVar20.d;
                                                                            final long j8 = dtqsVar20.e;
                                                                            return eika.k(dureVar.b(str15, uri), new eooz() { // from class: duqv
                                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                @Override // defpackage.eooz
                                                                                public final ListenableFuture a(Object obj7) {
                                                                                    ejwi ejwiVar4 = (ejwi) obj7;
                                                                                    if (ejwiVar4.g()) {
                                                                                        return (ListenableFuture) ejwiVar4.c();
                                                                                    }
                                                                                    final dtpg dtpgVar5 = dtpgVar4;
                                                                                    final dtrk dtrkVar6 = dtrkVar5;
                                                                                    final long j9 = j8;
                                                                                    final String str17 = str16;
                                                                                    durd durdVar = duqpVar;
                                                                                    final Uri uri2 = uri;
                                                                                    String str18 = str15;
                                                                                    final dure dureVar2 = dureVar;
                                                                                    return dureVar2.a(str18, uri2, durdVar, new eooz() { // from class: durb
                                                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                        @Override // defpackage.eooz
                                                                                        public final ListenableFuture a(Object obj8) {
                                                                                            long j10;
                                                                                            dtpg dtpgVar6 = dtpgVar5;
                                                                                            int iD = dtpgVar6.a().d();
                                                                                            long j11 = iD;
                                                                                            long j12 = j9;
                                                                                            dure dureVar3 = dureVar2;
                                                                                            String str19 = str17;
                                                                                            dtrk dtrkVar7 = dtrkVar6;
                                                                                            if (j11 != j12) {
                                                                                                durt.p("%s: expected file size (%d) does not match source file size (%d) -- using source file size for storage check; file: %s", "MddFileDownloader", Long.valueOf(j12), Integer.valueOf(iD), str19);
                                                                                                j10 = j11;
                                                                                            } else {
                                                                                                j10 = j12;
                                                                                            }
                                                                                            try {
                                                                                                dure.e(dureVar3.a, str19, j10, dtrkVar7, dureVar3.h);
                                                                                                Uri uri3 = uri2;
                                                                                                dtzm dtzmVarH = dtzn.h();
                                                                                                dtzmVarH.i(str19);
                                                                                                dtzmVarH.g(uri3);
                                                                                                ((dtzd) dtzmVarH).a = ejwi.j(new dtzf(dtpgVar6));
                                                                                                return ((dtzo) dureVar3.b.get()).b(dtzmVarH.j());
                                                                                            } catch (dtox e) {
                                                                                                durt.h("%s: Not enough space to download file %s", "MddFileDownloader", str19);
                                                                                                return eork.h(e);
                                                                                            }
                                                                                        }
                                                                                    });
                                                                                }
                                                                            }, dureVar.g);
                                                                        }
                                                                    }, executor3);
                                                                }
                                                            }, executor2);
                                                        }
                                                    }, dunzVar.l);
                                                }
                                                dtov dtovVarA2 = dtox.a();
                                                dtovVarA2.a = dtow.INVALID_INLINE_FILE_URL_SCHEME;
                                                dtovVarA2.b = "Importing an inline file requires inlinefile scheme";
                                                return eork.h(dtovVarA2.a());
                                            }
                                        }));
                                        dtqyVar = dtqyVar3;
                                    }
                                }
                            }
                        }, executor).d(Exception.class, new eooz() { // from class: dufi
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: E */
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // defpackage.eooz
                            public final ListenableFuture a(Object obj2) {
                                final Exception exc = (Exception) obj2;
                                boolean z = exc instanceof dtox;
                                final dugr dugrVar2 = dugrVar;
                                ListenableFuture listenableFutureR2 = eorv.a;
                                final long j6 = j5;
                                final String str12 = str11;
                                final dtrw dtrwVar7 = dtrwVar6;
                                if (z) {
                                    final dtox dtoxVar = (dtox) exc;
                                    durt.c("%s: Logging DownloadException, resultCode = %s", "FileGroupManager", dtoxVar.a);
                                    listenableFutureR2 = dugrVar2.r(listenableFutureR2, new eooz() { // from class: duet
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.eooz
                                        public final ListenableFuture a(Object obj3) {
                                            return dugrVar2.n(dtrwVar7, dtoxVar, j6, str12);
                                        }
                                    });
                                } else if (exc instanceof dtmi) {
                                    durt.b("%s: Logging AggregateException", "FileGroupManager");
                                    ekgb ekgbVar2 = ((dtmi) exc).a;
                                    int i8 = ((ekoe) ekgbVar2).c;
                                    for (int i9 = 0; i9 < i8; i9++) {
                                        Throwable th = (Throwable) ekgbVar2.get(i9);
                                        if (th instanceof dtox) {
                                            final dtox dtoxVar2 = (dtox) th;
                                            listenableFutureR2 = dugrVar2.r(listenableFutureR2, new eooz() { // from class: dueu
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // defpackage.eooz
                                                public final ListenableFuture a(Object obj3) {
                                                    return dugrVar2.n(dtrwVar7, dtoxVar2, j6, str12);
                                                }
                                            });
                                        } else {
                                            durt.n("%s: Expecting DownloadExceptions in AggregateException", "FileGroupManager");
                                            durt.e(th, "%s: Received non-DownloadException for a download", "FileGroupManager");
                                        }
                                    }
                                }
                                return dugrVar2.r(listenableFutureR2, new eooz() { // from class: duev
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.eooz
                                    public final ListenableFuture a(Object obj3) {
                                        return eork.h(exc);
                                    }
                                });
                            }
                        }, executor);
                    }
                }, dukuVar.n);
            }
        }, this.i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dtsl
    public final ListenableFuture i(final dtvn dtvnVar) {
        return this.p.b(new eooy() { // from class: dttr
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooy
            public final ListenableFuture a() {
                final dtvl dtvlVar = this.a;
                dvaq dvaqVarE = dvaq.e(dtvlVar.d.f());
                final dtvn dtvnVar2 = dtvnVar;
                return dvaqVarE.g(new eooz() { // from class: dtub
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.eooz
                    public final ListenableFuture a(Object obj) {
                        ekhv ekhvVar = new ekhv();
                        for (duon duonVar : (List) obj) {
                            dtvn dtvnVar3 = dtvnVar2;
                            dtmu dtmuVar = (dtmu) dtvnVar3;
                            if (dtvy.a((Account) ((ejwt) dtmuVar.b).a).equals(duonVar.b().e)) {
                                ejwi ejwiVar = dtmuVar.a;
                                dtpc dtpcVarB = dtpc.b(duonVar.a().j);
                                if (dtpcVarB == null) {
                                    dtpcVarB = dtpc.GDD_UNKNOWN;
                                }
                                if (((dtpc) ((ejwt) ejwiVar).a).equals(dtpcVarB)) {
                                    dtrv dtrvVar = (dtrv) duonVar.b().toBuilder();
                                    dtrvVar.copyOnWrite();
                                    dtrw dtrwVar = (dtrw) dtrvVar.instance;
                                    dtrwVar.b &= -9;
                                    dtrwVar.f = false;
                                    ekhvVar.c((dtrw) dtrvVar.build());
                                }
                            }
                        }
                        final ekhx ekhxVarG = ekhvVar.g();
                        if (ekhxVarG.isEmpty()) {
                            dtmv dtmvVar = new dtmv();
                            dtmvVar.b(0);
                            return eork.i(dtmvVar.a());
                        }
                        dtvl dtvlVar2 = dtvlVar;
                        final ekgb ekgbVarG = ekhxVarG.g();
                        durt.c("%s removeFileGroups for %d groups", "MDDManager", Integer.valueOf(ekgbVarG.size()));
                        final duku dukuVar = dtvlVar2.d;
                        return eika.j(eika.k(dukuVar.h(), new eooz() { // from class: dukk
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.eooz
                            public final ListenableFuture a(Object obj2) {
                                final List list = ekgbVarG;
                                final HashMap mapH = ekmi.h(list.size());
                                final HashMap mapH2 = ekmi.h(list.size());
                                final HashSet hashSet = new HashSet();
                                final ArrayList arrayList = new ArrayList(list.size());
                                final dugr dugrVar = dukuVar.d;
                                eooy eooyVar = new eooy() { // from class: dude
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.eooy
                                    public final ListenableFuture a() {
                                        final List list2 = list;
                                        final ArrayList arrayList2 = new ArrayList(list2.size());
                                        Iterator it = list2.iterator();
                                        while (true) {
                                            final Map map = mapH;
                                            final dugr dugrVar2 = dugrVar;
                                            if (!it.hasNext()) {
                                                return dvat.a(arrayList2).b(new eooy() { // from class: dubv
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // defpackage.eooy
                                                    public final ListenableFuture a() throws dtmi {
                                                        dtmi.d(arrayList2, "Unable to clear SPE Sync Reasons", new Object[0]);
                                                        final Map map2 = map;
                                                        ekgb ekgbVarN = ekgb.n(map2.keySet());
                                                        final dugr dugrVar3 = dugrVar2;
                                                        ListenableFuture listenableFutureJ = dugrVar3.d.j(ekgbVarN);
                                                        final List list3 = list2;
                                                        return dugrVar3.r(listenableFutureJ, new eooz() { // from class: duce
                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                            @Override // defpackage.eooz
                                                            public final ListenableFuture a(Object obj3) {
                                                                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                                                                Map map3 = map2;
                                                                if (zBooleanValue) {
                                                                    map3.values();
                                                                    return eorv.a;
                                                                }
                                                                dugr dugrVar4 = dugrVar3;
                                                                List list4 = list3;
                                                                durt.i("%s: Failed to remove %d pending versions of %d requested groups", "FileGroupManager", Integer.valueOf(map3.size()), Integer.valueOf(list4.size()));
                                                                dugrVar4.b.l(1036);
                                                                return eork.h(new IOException("Failed to remove pending group keys, count = " + list4.size()));
                                                            }
                                                        });
                                                    }
                                                }, dugrVar2.h);
                                            }
                                            final Set set = hashSet;
                                            dtrv dtrvVar2 = (dtrv) ((dtrw) it.next()).toBuilder();
                                            dtrvVar2.copyOnWrite();
                                            dtrw dtrwVar2 = (dtrw) dtrvVar2.instance;
                                            dtrwVar2.b |= 8;
                                            dtrwVar2.f = false;
                                            final dtrw dtrwVar3 = (dtrw) dtrvVar2.build();
                                            arrayList2.add(dvaq.e(dugrVar2.d.g(dtrwVar3)).g(new eooz() { // from class: dubu
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // defpackage.eooz
                                                public final ListenableFuture a(Object obj3) {
                                                    int iA;
                                                    dtqy dtqyVar = (dtqy) obj3;
                                                    if (dtqyVar == null) {
                                                        return eorv.a;
                                                    }
                                                    map.put(dtrwVar3, dtqyVar);
                                                    Iterator<E> it2 = dtqyVar.p.iterator();
                                                    while (true) {
                                                        int i = 1;
                                                        if (!it2.hasNext()) {
                                                            break;
                                                        }
                                                        dtqs dtqsVar = (dtqs) it2.next();
                                                        int iA2 = dtqw.a(dtqyVar.k);
                                                        if (iA2 != 0) {
                                                            i = iA2;
                                                        }
                                                        set.add(duob.a(dtqsVar, i));
                                                    }
                                                    ejwi ejwiVar2 = dugrVar2.j;
                                                    return (!ejwiVar2.g() || (iA = dvao.a(dtqyVar.s)) == 0 || iA == 1) ? eorv.a : ((dvcz) ((ejxr) ejwiVar2.c()).get()).a();
                                                }
                                            }, dugrVar2.h));
                                        }
                                    }
                                };
                                Executor executor = dugrVar.h;
                                return dvaq.e(eika.i(eooyVar, executor)).g(new eooz() { // from class: dudf
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.eooz
                                    public final ListenableFuture a(Object obj3) {
                                        final List list2 = list;
                                        final ArrayList arrayList2 = new ArrayList(list2.size());
                                        Iterator it = list2.iterator();
                                        while (true) {
                                            final Map map = mapH2;
                                            final dugr dugrVar2 = dugrVar;
                                            if (!it.hasNext()) {
                                                return dvat.a(arrayList2).b(new eooy() { // from class: duca
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // defpackage.eooy
                                                    public final ListenableFuture a() throws dtmi {
                                                        dtmi.d(arrayList2, "Unable to read downloaded file groups to remove", new Object[0]);
                                                        final Map map2 = map;
                                                        ekgb ekgbVarN = ekgb.n(map2.keySet());
                                                        final dugr dugrVar3 = dugrVar2;
                                                        ListenableFuture listenableFutureJ = dugrVar3.d.j(ekgbVarN);
                                                        final List list3 = list2;
                                                        return dugrVar3.r(listenableFutureJ, new eooz() { // from class: duck
                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                            @Override // defpackage.eooz
                                                            public final ListenableFuture a(Object obj4) {
                                                                boolean zBooleanValue = ((Boolean) obj4).booleanValue();
                                                                Map map3 = map2;
                                                                if (zBooleanValue) {
                                                                    map3.values();
                                                                    return eorv.a;
                                                                }
                                                                dugr dugrVar4 = dugrVar3;
                                                                durt.i("%s: Failed to remove %d downloaded versions of %d requested groups", "FileGroupManager", Integer.valueOf(map3.size()), Integer.valueOf(list3.size()));
                                                                dugrVar4.b.l(1036);
                                                                return eork.h(new IOException("Failed to remove downloaded groups, count = " + map3.size()));
                                                            }
                                                        });
                                                    }
                                                }, dugrVar2.h);
                                            }
                                            final List list3 = arrayList;
                                            dtrv dtrvVar2 = (dtrv) ((dtrw) it.next()).toBuilder();
                                            dtrvVar2.copyOnWrite();
                                            dtrw dtrwVar2 = (dtrw) dtrvVar2.instance;
                                            dtrwVar2.b |= 8;
                                            dtrwVar2.f = true;
                                            final dtrw dtrwVar3 = (dtrw) dtrvVar2.build();
                                            arrayList2.add(dugrVar2.r(dugrVar2.d.g(dtrwVar3), new eooz() { // from class: dubr
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // defpackage.eooz
                                                public final ListenableFuture a(Object obj4) {
                                                    dtqy dtqyVar = (dtqy) obj4;
                                                    if (dtqyVar != null) {
                                                        List list4 = list3;
                                                        map.put(dtrwVar3, dtqyVar);
                                                        list4.add(dtqyVar);
                                                    }
                                                    return eorv.a;
                                                }
                                            }));
                                        }
                                    }
                                }, executor).g(new eooz() { // from class: dudg
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.eooz
                                    public final ListenableFuture a(Object obj3) {
                                        if (mapH2.isEmpty()) {
                                            return eorv.a;
                                        }
                                        List list2 = arrayList;
                                        final ArrayList arrayList2 = new ArrayList();
                                        Iterator it = list2.iterator();
                                        while (true) {
                                            final dugr dugrVar2 = dugrVar;
                                            if (!it.hasNext()) {
                                                return dvat.a(arrayList2).a(new Callable() { // from class: dufe
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // java.util.concurrent.Callable
                                                    public final Object call() throws dtmi {
                                                        dtmi.d(arrayList2, "Unable to add removed downloaded groups as stale", new Object[0]);
                                                        return null;
                                                    }
                                                }, dugrVar2.h);
                                            }
                                            final dtqy dtqyVar = (dtqy) it.next();
                                            arrayList2.add(dugrVar2.r(dugrVar2.d.a(dtqyVar), new eooz() { // from class: dufd
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // defpackage.eooz
                                                public final ListenableFuture a(Object obj4) {
                                                    if (((Boolean) obj4).booleanValue()) {
                                                        return eorv.a;
                                                    }
                                                    dtqy dtqyVar2 = dtqyVar;
                                                    dugr dugrVar3 = dugrVar2;
                                                    durt.h("%s: Failed to add to stale for group: '%s';", "FileGroupManager", dtqyVar2.d);
                                                    dugrVar3.b.l(1036);
                                                    return eork.h(new IOException("Failed to add downloaded group to stale: ".concat(String.valueOf(dtqyVar2.d))));
                                                }
                                            }));
                                        }
                                    }
                                }, executor).g(new eooz() { // from class: dudh
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.eooz
                                    public final ListenableFuture a(Object obj3) {
                                        if (mapH.isEmpty()) {
                                            return eorv.a;
                                        }
                                        final Set set = hashSet;
                                        final dugr dugrVar2 = dugrVar;
                                        final ekhv ekhvVar2 = new ekhv();
                                        return dugrVar2.r(dugrVar2.q(dugrVar2.d.c(), new ejvr() { // from class: dues
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.ejvr
                                            public final Object apply(Object obj4) {
                                                Iterator it = ((List) obj4).iterator();
                                                while (true) {
                                                    ekhv ekhvVar3 = ekhvVar2;
                                                    if (!it.hasNext()) {
                                                        return ekhvVar3.g();
                                                    }
                                                    dtqy dtqyVarA = ((duon) it.next()).a();
                                                    for (dtqs dtqsVar : dtqyVarA.p) {
                                                        int iA = dtqw.a(dtqyVarA.k);
                                                        if (iA == 0) {
                                                            iA = 1;
                                                        }
                                                        ekhvVar3.c(duob.a(dtqsVar, iA));
                                                    }
                                                }
                                            }
                                        }), new eooz() { // from class: dubw
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.eooz
                                            public final ListenableFuture a(Object obj4) {
                                                ekhx ekhxVar = (ekhx) obj4;
                                                final ArrayList arrayList2 = new ArrayList();
                                                Iterator it = set.iterator();
                                                while (true) {
                                                    dugr dugrVar3 = dugrVar2;
                                                    if (!it.hasNext()) {
                                                        return dvat.a(arrayList2).a(new Callable() { // from class: dudb
                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                            @Override // java.util.concurrent.Callable
                                                            public final Object call() throws dtmi {
                                                                dtmi.d(arrayList2, "Unable to cancel downloads for removed groups", new Object[0]);
                                                                return null;
                                                            }
                                                        }, dugrVar3.h);
                                                    }
                                                    dtsd dtsdVar = (dtsd) it.next();
                                                    if (!ekhxVar.contains(dtsdVar)) {
                                                        arrayList2.add(dugrVar3.e.a(dtsdVar));
                                                    }
                                                }
                                            }
                                        });
                                    }
                                }, executor);
                            }
                        }, dukuVar.n), new ejvr() { // from class: dttj
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.ejvr
                            public final Object apply(Object obj2) {
                                dtmv dtmvVar2 = new dtmv();
                                dtmvVar2.b(ekhxVarG.size());
                                return dtmvVar2.a();
                            }
                        }, dtvlVar2.i);
                    }
                }, dtvlVar.i);
            }
        }, this.i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dtsl
    public final ListenableFuture j(final ejwi ejwiVar) {
        return this.p.a(new Callable() { // from class: dtsz
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                dtvl dtvlVar = this.a;
                ejwi ejwiVar2 = dtvlVar.c;
                if (!ejwiVar2.g()) {
                    durt.g("%s: Called schedulePeriodicTasksInternal when taskScheduler is not provided.", "MobileDataDownload");
                    return null;
                }
                ejwi ejwiVar3 = ejwiVar;
                dtvv dtvvVar = (dtvv) ejwiVar2.c();
                ekgi ekgiVar = new ekgi();
                dtpi dtpiVar = dtvlVar.f;
                ekgiVar.i("MDD.CHARGING.PERIODIC.TASK", dtvw.a(dtpiVar.w()));
                ekgiVar.i("MDD.MAINTENANCE.PERIODIC.GCM.TASK", dtvw.a(dtpiVar.v()));
                ekgiVar.i("MDD.CELLULAR.CHARGING.PERIODIC.TASK", dtvw.a(dtpiVar.u()));
                ekgiVar.i("MDD.WIFI.CHARGING.PERIODIC.TASK", dtvw.a(dtpiVar.x()));
                ekgp ekgpVarC = ekgiVar.c();
                dtvvVar.a("MDD.CHARGING.PERIODIC.TASK", dtpiVar.q(), 3, dtvl.t(ejwiVar3, ekgpVarC, "MDD.CHARGING.PERIODIC.TASK"));
                dtvvVar.a("MDD.MAINTENANCE.PERIODIC.GCM.TASK", dtpiVar.r(), 3, dtvl.t(ejwiVar3, ekgpVarC, "MDD.MAINTENANCE.PERIODIC.GCM.TASK"));
                dtvvVar.a("MDD.CELLULAR.CHARGING.PERIODIC.TASK", dtpiVar.p(), 1, dtvl.t(ejwiVar3, ekgpVarC, "MDD.CELLULAR.CHARGING.PERIODIC.TASK"));
                dtvvVar.a("MDD.WIFI.CHARGING.PERIODIC.TASK", dtpiVar.s(), 2, dtvl.t(ejwiVar3, ekgpVarC, "MDD.WIFI.CHARGING.PERIODIC.TASK"));
                return null;
            }
        }, this.i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v11, resolved type: V */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.dtsl
    public final String k() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        final PrintWriter printWriter = new PrintWriter(byteArrayOutputStream);
        try {
            final duku dukuVar = this.d;
            ((eooi) eika.k(dukuVar.h(), new eooz() { // from class: dujp
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.eooz
                public final ListenableFuture a(Object obj) {
                    final PrintWriter printWriter2 = printWriter;
                    printWriter2.println("==== MDD_FILE_GROUP_MANAGER ====");
                    printWriter2.println("MDD_FRESH_FILE_GROUPS:");
                    final duku dukuVar2 = dukuVar;
                    final dugr dugrVar = dukuVar2.d;
                    return eika.k(dugrVar.r(dugrVar.r(dugrVar.d.c(), new eooz() { // from class: duep
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.eooz
                        public final ListenableFuture a(Object obj2) {
                            ArrayList arrayList = new ArrayList((List) obj2);
                            Collections.sort(arrayList, new Comparator() { // from class: dufc
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.Comparator
                                public final int compare(Object obj3, Object obj4) {
                                    duon duonVar = (duon) obj3;
                                    duon duonVar2 = (duon) obj4;
                                    return ekdr.b.c(duonVar.b().c, duonVar2.b().c).c(duonVar.b().e, duonVar2.b().e).a();
                                }
                            });
                            int size = arrayList.size();
                            for (int i = 0; i < size; i++) {
                                PrintWriter printWriter3 = printWriter2;
                                duon duonVar = (duon) arrayList.get(i);
                                printWriter3.format("GroupName: %s\nAccount: %s\nDataFileGroup:\n %s\n\n", duonVar.b().c, duonVar.b().e, duonVar.a().toString());
                            }
                            return eorv.a;
                        }
                    }), new eooz() { // from class: duez
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.eooz
                        public final ListenableFuture a(Object obj2) {
                            final PrintWriter printWriter3 = printWriter2;
                            printWriter3.println("MDD_STALE_FILE_GROUPS:");
                            dugr dugrVar2 = dugrVar;
                            return dugrVar2.r(dugrVar2.d.e(), new eooz() { // from class: duch
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.eooz
                                public final ListenableFuture a(Object obj3) {
                                    for (dtqy dtqyVar : (List) obj3) {
                                        PrintWriter printWriter4 = printWriter3;
                                        printWriter4.format("GroupName: %s\nDataFileGroup:\n%s\n", dtqyVar.d, dtqyVar.toString());
                                    }
                                    return eorv.a;
                                }
                            });
                        }
                    }), new eooz() { // from class: duje
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.eooz
                        public final ListenableFuture a(Object obj2) {
                            final PrintWriter printWriter3 = printWriter2;
                            printWriter3.println("==== MDD_SHARED_FILES ====");
                            final dunz dunzVar = dukuVar2.f;
                            return eika.k(dunzVar.c.c(), new eooz() { // from class: dunx
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.eooz
                                public final ListenableFuture a(Object obj3) {
                                    ListenableFuture listenableFutureK = eorv.a;
                                    for (final dtsd dtsdVar : (List) obj3) {
                                        final PrintWriter printWriter4 = printWriter3;
                                        final dunz dunzVar2 = dunzVar;
                                        listenableFutureK = eika.k(listenableFutureK, new eooz() { // from class: dumw
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.eooz
                                            public final ListenableFuture a(Object obj4) {
                                                final dunz dunzVar3 = dunzVar2;
                                                final PrintWriter printWriter5 = printWriter4;
                                                duoc duocVar = dunzVar3.c;
                                                final dtsd dtsdVar2 = dtsdVar;
                                                return eika.k(duocVar.e(dtsdVar2), new eooz() { // from class: dund
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // defpackage.eooz
                                                    public final ListenableFuture a(Object obj5) {
                                                        dtsh dtshVar = (dtsh) obj5;
                                                        if (dtshVar == null) {
                                                            durt.g("%s: Unable to read sharedFile from shared preferences.", "SharedFileManager");
                                                            return eorv.a;
                                                        }
                                                        dtsd dtsdVar3 = dtsdVar2;
                                                        PrintWriter printWriter6 = printWriter5;
                                                        printWriter6.format("FileKey: %s\nFileName: %s\nSharedFile: %s\n", dtsdVar3, dtshVar.c, dtshVar.toString());
                                                        if (dtshVar.e) {
                                                            printWriter6.format("Checksum Android-shared file: %s\n", dtshVar.g);
                                                        } else {
                                                            dunz dunzVar4 = dunzVar3;
                                                            int iA = dtqw.a(dtsdVar3.f);
                                                            Uri uriE = duto.e(dunzVar4.a, iA == 0 ? 1 : iA, dtshVar.c, dtsdVar3.e, dunzVar4.b, dunzVar4.k, false);
                                                            if (uriE != null) {
                                                                printWriter6.format("Checksum downloaded file: %s\n", duqr.b(dunzVar4.e, uriE));
                                                            }
                                                        }
                                                        return eorv.a;
                                                    }
                                                }, dunzVar3.l);
                                            }
                                        }, dunzVar2.l);
                                    }
                                    return listenableFutureK;
                                }
                            }, dunzVar.l);
                        }
                    }, dukuVar2.n);
                }
            }, dukuVar.n)).r(3L, TimeUnit.SECONDS);
            printWriter.println("==== MOBSTORE_DEBUG_INFO ====");
            final ecev ecevVar = this.e;
            printWriter.print(String.format("Registered Mobstore Plugins:\n\nBackends:\n%1$s\n\nTransforms:\n%2$s\n\nMonitors:\n%3$s", TextUtils.join(",\n", ekpg.k(ekis.f(ecevVar.a.keySet(), new ejvr() { // from class: eces
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejvr
                public final Object apply(Object obj) {
                    String str = (String) obj;
                    return String.format("protocol: %1$s, class: %2$s", str, ((echo) ecevVar.a.get(str)).getClass().getSimpleName());
                }
            }))), TextUtils.join(",\n", ekpg.k(ekis.f(ecevVar.b.values(), new ejvr() { // from class: ecet
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejvr
                public final Object apply(Object obj) {
                    return ((echu) obj).getClass().getSimpleName();
                }
            }))), TextUtils.join(",\n", ekpg.k(ekis.f(ecevVar.c, new ejvr() { // from class: eceu
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejvr
                public final Object apply(Object obj) {
                    return ((echs) obj).getClass().getSimpleName();
                }
            })))));
            printWriter.println("==== END MOBSTORE_DEBUG_INFO ====");
            printWriter.println("==== MDD Backgground Task Info ===");
            ekqg ekqgVarListIterator = ((dtot) this.p.b(new eooy() { // from class: dtte
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.eooy
                public final ListenableFuture a() {
                    duku dukuVar2 = this.a.d;
                    return dvaq.e(dukuVar2.q.e()).f(new ejvr() { // from class: dujo
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejvr
                        public final Object apply(Object obj) {
                            ekgp ekgpVar = (ekgp) obj;
                            boolean z = duku.a;
                            if (ekgpVar != null) {
                                return new dtml(ekgpVar);
                            }
                            throw new NullPointerException("Null backgroundTaskLastRunTimestamps");
                        }
                    }, dukuVar2.n);
                }
            }, this.i).get(3L, TimeUnit.SECONDS)).a().entrySet().listIterator();
            while (ekqgVarListIterator.hasNext()) {
                Map.Entry entry = (Map.Entry) ekqgVarListIterator.next();
                printWriter.printf("Background task %s last run at %s UTC \n", entry.getKey(), entry.getValue());
                printWriter.printf("Time now is %s UTC \n", Instant.ofEpochMilli(this.m.a()));
            }
            printWriter.println("==== END MDD Background Task Info ====");
            printWriter.flush();
            return byteArrayOutputStream.toString();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            String str = String.format("%s: Couldn't get debug info: %s", "MobileDataDownload", e);
            durt.f(str);
            return str;
        } catch (ExecutionException e2) {
            e = e2;
            String str2 = String.format("%s: Couldn't get debug info: %s", "MobileDataDownload", e);
            durt.f(str2);
            return str2;
        } catch (TimeoutException e3) {
            e = e3;
            String str22 = String.format("%s: Couldn't get debug info: %s", "MobileDataDownload", e);
            durt.f(str22);
            return str22;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dtsl
    public final void l(final String str) {
        durt.c("%s: CancelForegroundDownload for key = %s", "MobileDataDownload", str);
        eika.k(this.g.d(str), new eooz() { // from class: dtud
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                ejwi ejwiVar = (ejwi) obj;
                if (ejwiVar.g()) {
                    durt.l("%s: CancelForegroundDownload future found for key = %s, cancelling...", "MobileDataDownload", str);
                    ((ListenableFuture) ejwiVar.c()).cancel(false);
                }
                return eorv.a;
            }
        }, this.i);
        this.o.b(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dtsl
    public final ListenableFuture m(final String str, ejwi ejwiVar) {
        ListenableFuture listenableFutureG = g(str);
        final ejwi ejwiVarB = ejwiVar.b(new ejvr() { // from class: dtuf
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                dtvr dtvrVar = (dtvr) obj;
                eokc eokcVar = (eokc) eokf.a.createBuilder();
                long jA = dtvrVar.a();
                eokcVar.copyOnWrite();
                eokf eokfVar = (eokf) eokcVar.instance;
                eokfVar.b |= 1;
                eokfVar.c = jA;
                int iE = dtvrVar.e() - 1;
                int i = iE != 0 ? iE != 2 ? 3 : 4 : 2;
                eokcVar.copyOnWrite();
                eokf eokfVar2 = (eokf) eokcVar.instance;
                eokfVar2.d = i - 1;
                eokfVar2.b |= 2;
                boolean zB = dtvrVar.b();
                eokcVar.copyOnWrite();
                eokf eokfVar3 = (eokf) eokcVar.instance;
                eokfVar3.b = 4 | eokfVar3.b;
                eokfVar3.e = zB;
                boolean zC = dtvrVar.c();
                eokcVar.copyOnWrite();
                eokf eokfVar4 = (eokf) eokcVar.instance;
                eokfVar4.b |= 8;
                eokfVar4.f = zC;
                boolean zD = dtvrVar.d();
                eokcVar.copyOnWrite();
                eokf eokfVar5 = (eokf) eokcVar.instance;
                eokfVar5.b |= 16;
                eokfVar5.g = zD;
                dtvrVar.f();
                eokcVar.copyOnWrite();
                eokf eokfVar6 = (eokf) eokcVar.instance;
                eokfVar6.h = 1;
                eokfVar6.b |= 32;
                return (eokf) eokcVar.build();
            }
        });
        dvaq dvaqVarE = dvaq.e(listenableFutureG);
        eooz eoozVar = new eooz() { // from class: dtug
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                return this.a.b.b(str, ejud.a, ejwiVarB);
            }
        };
        Executor executor = this.i;
        return dvaqVarE.g(eoozVar, executor).d(Exception.class, new eooz() { // from class: dtuh
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                final Throwable cause = (Exception) obj;
                if (cause instanceof ExecutionException) {
                    ExecutionException executionException = (ExecutionException) cause;
                    if (executionException.getCause() != null) {
                        cause = executionException.getCause();
                    }
                }
                ejwi ejwiVar2 = ejwiVarB;
                String str2 = str;
                dtvl dtvlVar = this.a;
                cause.getClass();
                return dvaq.e(dtvlVar.b.b(str2, ejwi.j(cause), ejwiVar2)).g(new eooz() { // from class: dtua
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.eooz
                    public final ListenableFuture a(Object obj2) {
                        return eork.h(cause);
                    }
                }, dtvlVar.i);
            }
        }, executor);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ListenableFuture q(final dtoz dtozVar) {
        dtmn dtmnVar = (dtmn) dtozVar;
        ejwi ejwiVar = dtmnVar.b;
        final String str = dtmnVar.a;
        final duab duabVarC = duab.c(str, ejwiVar);
        dtrv dtrvVar = (dtrv) dtrw.a.createBuilder();
        dtrvVar.copyOnWrite();
        dtrw dtrwVar = (dtrw) dtrvVar.instance;
        dtrwVar.b |= 1;
        dtrwVar.c = str;
        String packageName = this.a.getPackageName();
        dtrvVar.copyOnWrite();
        dtrw dtrwVar2 = (dtrw) dtrvVar.instance;
        packageName.getClass();
        dtrwVar2.b |= 2;
        dtrwVar2.d = packageName;
        if (ejwiVar.g()) {
            String strA = dtvy.a((Account) ejwiVar.c());
            dtrvVar.copyOnWrite();
            dtrw dtrwVar3 = (dtrw) dtrvVar.instance;
            dtrwVar3.b |= 4;
            dtrwVar3.e = strA;
        }
        final dtrw dtrwVar4 = (dtrw) dtrvVar.build();
        return this.p.b(new eooy() { // from class: dtti
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooy
            public final ListenableFuture a() {
                duaa duaaVar = (duaa) duabVarC;
                final dtvl dtvlVar = this.a;
                dutv dutvVar = dtvlVar.h;
                String str2 = duaaVar.a;
                final ListenableFuture listenableFutureD = dtvlVar.g.d(str2);
                final ListenableFuture listenableFutureD2 = dutvVar.d(str2);
                dvas dvasVarD = dvat.d(listenableFutureD, listenableFutureD2);
                final dtrw dtrwVar5 = dtrwVar4;
                final dtoz dtozVar2 = dtozVar;
                final String str3 = str;
                return dvasVarD.b(new eooy() { // from class: dttk
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.eooy
                    public final ListenableFuture a() {
                        ListenableFuture listenableFuture = listenableFutureD;
                        if (((ejwi) eork.q(listenableFuture)).g()) {
                            return eork.i(new duaj((ListenableFuture) ((ejwi) eork.q(listenableFuture)).c()));
                        }
                        ListenableFuture listenableFuture2 = listenableFutureD2;
                        if (((ejwi) eork.q(listenableFuture2)).g()) {
                            return eork.i(new duaj((ListenableFuture) ((ejwi) eork.q(listenableFuture2)).c()));
                        }
                        final String str4 = str3;
                        final dtoz dtozVar3 = dtozVar2;
                        final dtrw dtrwVar6 = dtrwVar5;
                        final dtvl dtvlVar2 = dtvlVar;
                        ListenableFuture listenableFutureG = dtvlVar2.d.g(dtrwVar6, false);
                        eooz eoozVar = new eooz() { // from class: dttp
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.eooz
                            public final ListenableFuture a(Object obj) {
                                dtvl dtvlVar3 = dtvlVar2;
                                final dtqy dtqyVar = (dtqy) obj;
                                return eika.j(dtvlVar3.d.g(dtrwVar6, true), new ejvr() { // from class: dtuc
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.ejvr
                                    public final Object apply(Object obj2) {
                                        return new duom(dtqyVar, (dtqy) obj2);
                                    }
                                }, dtvlVar3.i);
                            }
                        };
                        Executor executor = dtvlVar2.i;
                        return eika.k(eika.k(listenableFutureG, eoozVar, executor), new eooz() { // from class: dttq
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.eooz
                            public final ListenableFuture a(Object obj) {
                                duoo duooVar = (duoo) obj;
                                if (duooVar.b() != null) {
                                    dtqy dtqyVarB = duooVar.b();
                                    dtqyVarB.getClass();
                                    return eork.i(new duak(dtqyVarB));
                                }
                                dtrw dtrwVar7 = dtrwVar6;
                                if (duooVar.a() == null) {
                                    dtov dtovVarA = dtox.a();
                                    dtovVarA.a = dtow.GROUP_NOT_FOUND_ERROR;
                                    dtovVarA.b = "Nothing to download for file group: ".concat(String.valueOf(dtrwVar7.c));
                                    return eork.h(dtovVarA.a());
                                }
                                dtoz dtozVar4 = dtozVar3;
                                dtvl dtvlVar3 = dtvlVar2;
                                dtqy dtqyVarA = duooVar.a();
                                dtqyVarA.getClass();
                                ejwi ejwiVarO = dtvl.o(dtrwVar7, dtqyVarA, dtvlVar3.f);
                                dtmn dtmnVar2 = (dtmn) dtozVar4;
                                ejwi ejwiVar2 = dtmnVar2.b;
                                String strA2 = ejwiVar2.g() ? dtvy.a((Account) ejwiVar2.c()) : null;
                                String str5 = str4;
                                boolean z = dtmnVar2.f;
                                duku dukuVar = dtvlVar3.d;
                                Executor executor2 = dtvlVar3.i;
                                dvaq dvaqVarF = dvaq.e(dtvl.u(dtqyVarA, ejwiVarO, strA2, dtlz.DOWNLOADED, z, dukuVar, executor2, dtvlVar3.e)).f(new dtux(), executor2).f(new ejvr(false, dtozVar4, str5) { // from class: dttl
                                    public final /* synthetic */ boolean b = false;
                                    public final /* synthetic */ dtoz c;
                                    public final /* synthetic */ String d;

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    {
                                        this.c = dtozVar4;
                                        this.d = str5;
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.ejvr
                                    public final Object apply(Object obj2) {
                                        return (dtma) obj2;
                                    }
                                }, executor2);
                                eika.l(dvaqVarF.b, new dtvc(dtvlVar3, false, str5), executor2);
                                return dvaqVarF.f(new ejvr() { // from class: dttm
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.ejvr
                                    public final Object apply(Object obj2) {
                                        return new duai((dtma) obj2);
                                    }
                                }, eoqg.a);
                            }
                        }, executor);
                    }
                }, dtvlVar.i);
            }
        }, this.i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ListenableFuture r() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.n.iterator();
        while (it.hasNext()) {
            arrayList.add(((dtpd) it.next()).a(this));
        }
        return dvat.a(arrayList).a(new Callable() { // from class: dtui
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return null;
            }
        }, this.i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ListenableFuture v(dtrw dtrwVar, dtqy dtqyVar, boolean z, boolean z2) {
        ejwi ejwiVarO = o(dtrwVar, dtqyVar, this.f);
        String str = (dtrwVar.b & 4) != 0 ? dtrwVar.e : null;
        dtlz dtlzVar = z ? dtlz.DOWNLOADED : dtlz.PENDING;
        duku dukuVar = this.d;
        Executor executor = this.i;
        return eika.j(u(dtqyVar, ejwiVarO, str, dtlzVar, z2, dukuVar, executor, this.e), new ejvr() { // from class: dttu
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                dtma dtmaVar = (dtma) obj;
                if (dtmaVar != null) {
                    dtvl dtvlVar = this.a;
                    dtvlVar.b.h(dtvl.p(dtmaVar));
                }
                return dtmaVar;
            }
        }, executor);
    }
}
