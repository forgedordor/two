package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dunz {
    public final Context a;
    public final dtvq b;
    public final duoc c;
    public final dure d;
    public final ecev e;
    public final ejwi f;
    public final ejwi g;
    public final durk h;
    public final dtpi i;
    public final dugs j;
    public final ejwi k;
    public final Executor l;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dunz(Context context, dtvq dtvqVar, duoc duocVar, ecev ecevVar, dure dureVar, ejwi ejwiVar, ejwi ejwiVar2, durk durkVar, dtpi dtpiVar, dugs dugsVar, ejwi ejwiVar3, Executor executor) {
        this.a = context;
        this.b = dtvqVar;
        this.c = duocVar;
        this.e = ecevVar;
        this.d = dureVar;
        this.f = ejwiVar;
        this.g = ejwiVar2;
        this.h = durkVar;
        this.i = dtpiVar;
        this.j = dugsVar;
        this.k = ejwiVar3;
        this.l = executor;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ListenableFuture a(final dtsd dtsdVar) {
        return eika.k(this.c.e(dtsdVar), new eooz() { // from class: dums
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                dtsh dtshVar = (dtsh) obj;
                if (dtshVar == null) {
                    durt.g("%s: Unable to read sharedFile from shared preferences.", "SharedFileManager");
                    return eork.h(new duoa());
                }
                dtru dtruVarB = dtru.b(dtshVar.d);
                if (dtruVarB == null) {
                    dtruVarB = dtru.NONE;
                }
                if (dtruVarB != dtru.DOWNLOAD_COMPLETE) {
                    dtsd dtsdVar2 = dtsdVar;
                    dunz dunzVar = this.a;
                    int iA = dtqw.a(dtsdVar2.f);
                    if (iA == 0) {
                        iA = 1;
                    }
                    Uri uriE = duto.e(dunzVar.a, iA, dtshVar.c, dtsdVar2.e, dunzVar.b, dunzVar.k, false);
                    if (uriE != null) {
                        dunzVar.d.f(dtsdVar2.e, uriE);
                    }
                    dtru dtruVarB2 = dtru.b(dtshVar.d);
                    if (dtruVarB2 == null) {
                        dtruVarB2 = dtru.NONE;
                    }
                    if (dtruVarB2 == dtru.DOWNLOAD_IN_PROGRESS) {
                        duoc duocVar = dunzVar.c;
                        dtsg dtsgVar = (dtsg) dtshVar.toBuilder();
                        dtru dtruVar = dtru.SUBSCRIBED;
                        dtsgVar.copyOnWrite();
                        dtsh dtshVar2 = (dtsh) dtsgVar.instance;
                        dtshVar2.d = dtruVar.h;
                        dtshVar2.b |= 2;
                        return eika.k(duocVar.h(dtsdVar2, (dtsh) dtsgVar.build()), new eooz() { // from class: duns
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.eooz
                            public final ListenableFuture a(Object obj2) {
                                return eorv.a;
                            }
                        }, dunzVar.l);
                    }
                }
                return eorv.a;
            }
        }, this.l);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ListenableFuture b() {
        if (Build.VERSION.SDK_INT >= 30) {
            try {
                Context context = this.a;
                int i = ecfh.a;
                this.e.f(ecfg.a("*.lease", context.getPackageName(), 0L));
                this.h.l(1077);
            } catch (ecgh unused) {
                int i2 = durt.a;
                ekrg ekrgVar = durs.a;
                ((ekrd) ((ekrd) ekrgVar.f()).h("com/google/android/libraries/mdi/download/internal/logging/LogUtil", "v", 35, "LogUtil.java")).t("%s: Failed to release the leases in the android shared storage. UnsupportedFileStorageOperation was thrown", "SharedFileManager");
                ((ekrd) ekrgVar.f()).Q();
            } catch (IOException e) {
                durt.k(e, "%s: Failed to release the leases in the android shared storage", "SharedFileManager");
                this.h.l(1078);
            }
        }
        try {
            this.e.j(duto.a(this.a, this.k));
        } catch (IOException unused2) {
            this.b.a();
        }
        return eorv.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ListenableFuture c(final dtsd dtsdVar, final String str, final int i, final long j, final String str2, final dtrw dtrwVar, final dtqs dtqsVar, final dtrc dtrcVar, final dtrk dtrkVar, final int i2, final List list, final evqe evqeVar) {
        return eika.k(g(dtsdVar), new eooz() { // from class: dumr
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                dtsh dtshVar = (dtsh) obj;
                dtru dtruVarB = dtru.b(dtshVar.d);
                if (dtruVarB == null) {
                    dtruVarB = dtru.NONE;
                }
                if (dtruVarB == dtru.DOWNLOAD_COMPLETE) {
                    return eorv.a;
                }
                final dtsd dtsdVar2 = dtsdVar;
                final dtsg dtsgVar = (dtsg) dtshVar.toBuilder();
                int iA = dtqw.a(dtsdVar2.f);
                if (iA == 0) {
                    iA = 1;
                }
                final evqe evqeVar2 = evqeVar;
                final List list2 = list;
                final int i3 = i2;
                final dtrk dtrkVar2 = dtrkVar;
                final String str3 = str2;
                final long j2 = j;
                final int i4 = i;
                final dtrw dtrwVar2 = dtrwVar;
                final dtrc dtrcVar2 = dtrcVar;
                final dtqs dtqsVar2 = dtqsVar;
                String str4 = str;
                final dunz dunzVar = this.a;
                final ListenableFuture listenableFutureK = dunzVar.k(iA, str4, dtqsVar2.g);
                dvaq dvaqVarE = dvaq.e(listenableFutureK);
                eooz eoozVar = new eooz() { // from class: dunh
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.eooz
                    public final ListenableFuture a(Object obj2) {
                        dtsg dtsgVar2 = dtsgVar;
                        dtru dtruVar = dtru.DOWNLOAD_IN_PROGRESS;
                        dtsgVar2.copyOnWrite();
                        dtsh dtshVar2 = (dtsh) dtsgVar2.instance;
                        dtsh dtshVar3 = dtsh.a;
                        dtshVar2.d = dtruVar.h;
                        dtshVar2.b |= 2;
                        return dunzVar.c.h(dtsdVar2, (dtsh) dtsgVar2.build());
                    }
                };
                Executor executor = dunzVar.l;
                return dvaqVarE.g(eoozVar, executor).g(new eooz() { // from class: duni
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.eooz
                    public final ListenableFuture a(Object obj2) {
                        dtrc dtrcVar3;
                        Uri uri = (Uri) eork.q(listenableFutureK);
                        dunz dunzVar2 = dunzVar;
                        dtrw dtrwVar3 = dtrwVar2;
                        int i5 = i4;
                        int i6 = i3;
                        long j3 = j2;
                        List list3 = list2;
                        dtqs dtqsVar3 = dtqsVar2;
                        dtsd dtsdVar3 = dtsdVar2;
                        String str5 = str3;
                        dtrk dtrkVar3 = dtrkVar2;
                        evqe evqeVar3 = evqeVar2;
                        ejwi ejwiVar = dunzVar2.f;
                        if (!ejwiVar.g() || (dtrcVar3 = dtrcVar2) == null) {
                            duoc duocVar = dunzVar2.c;
                            ecev ecevVar = dunzVar2.e;
                            int iA2 = dtqw.a(dtsdVar3.f);
                            duqp duqpVar = new duqp(duocVar, ecevVar, dtqsVar3, iA2 != 0 ? iA2 : 1, dunzVar2.h, dtrwVar3, i5, j3, str5, dunzVar2.i, dunzVar2.l);
                            dunzVar2.i(dtrwVar3, uri);
                            return dunzVar2.d.d(dtsdVar3.e, dtrwVar3, i5, j3, str5, uri, dtqsVar3.d, dtqsVar3.e, dtrkVar3, duqpVar, i6, list3, evqeVar3);
                        }
                        Context context = dunzVar2.a;
                        duoc duocVar2 = dunzVar2.c;
                        ecev ecevVar2 = dunzVar2.e;
                        dtvq dtvqVar = dunzVar2.b;
                        int iA3 = dtqw.a(dtsdVar3.f);
                        duqi duqiVar = new duqi(context, duocVar2, ecevVar2, dtvqVar, dtqsVar3, iA3 != 0 ? iA3 : 1, (dtyx) ejwiVar.c(), dtrcVar3, dunzVar2.h, dtrwVar3, i5, j3, str5, dunzVar2.k, dunzVar2.i, dunzVar2.l);
                        dunzVar2.i(dtrwVar3, uri);
                        return dunzVar2.d.d(dtsdVar3.e, dtrwVar3, i5, j3, str5, uri, dtrcVar3.c, dtrcVar3.d, dtrkVar3, duqiVar, i6, list3, evqeVar3);
                    }
                }, executor);
            }
        }, this.l);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final ListenableFuture d(dtsd dtsdVar) {
        return eika.k(g(dtsdVar), new eooz() { // from class: dunt
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                dtru dtruVarB = dtru.b(((dtsh) obj).d);
                if (dtruVarB == null) {
                    dtruVarB = dtru.NONE;
                }
                return eork.i(dtruVarB);
            }
        }, this.l);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ListenableFuture e(final dtsd dtsdVar) {
        return eika.j(f(new ekph(dtsdVar)), new ejvr() { // from class: dunk
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                return (Uri) ((ekgp) obj).get(dtsdVar);
            }
        }, eoqg.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final ListenableFuture f(final ekhx ekhxVar) {
        return dvaq.e(this.c.f(ekhxVar)).g(new eooz() { // from class: duna
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                ekgp ekgpVar = (ekgp) obj;
                ekgi ekgiVar = new ekgi();
                ekqg ekqgVarListIterator = ekhxVar.listIterator();
                while (ekqgVarListIterator.hasNext()) {
                    dtsd dtsdVar = (dtsd) ekqgVarListIterator.next();
                    if (!ekgpVar.containsKey(dtsdVar)) {
                        durt.h("%s: getOnDeviceUris called on file that doesn't exist. Key = %s!", "SharedFileManager", dtsdVar);
                        return eork.h(new duoa());
                    }
                    dunz dunzVar = this.a;
                    dtsh dtshVar = (dtsh) ekgpVar.get(dtsdVar);
                    int iA = dtqw.a(dtsdVar.f);
                    if (iA == 0) {
                        iA = 1;
                    }
                    Uri uriE = duto.e(dunzVar.a, iA, dtshVar.c, dtshVar.g, dunzVar.b, dunzVar.k, dtshVar.e);
                    if (uriE != null) {
                        ekgiVar.i(dtsdVar, uriE);
                    }
                }
                return eork.i(ekgiVar.b());
            }
        }, this.l);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final ListenableFuture g(final dtsd dtsdVar) {
        return eika.k(this.c.e(dtsdVar), new eooz() { // from class: dumu
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                dtsh dtshVar = (dtsh) obj;
                if (dtshVar != null) {
                    return eork.i(dtshVar);
                }
                durt.h("%s: getSharedFile called on file that doesn't exist! Key = %s", "SharedFileManager", dtsdVar);
                return eork.h(new duoa());
            }
        }, this.l);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final ListenableFuture h(final dtrw dtrwVar, final int i, final long j, final String str, final dtqs dtqsVar, final dtsd dtsdVar, final dtrk dtrkVar, final int i2, final List list, final evqe evqeVar) {
        final ListenableFuture listenableFutureI;
        durt.c("%s: startDownload called for %s", "SharedFileManager", dtqsVar.d);
        if (dtqsVar.d.startsWith("inlinefile")) {
            dtov dtovVarA = dtox.a();
            dtovVarA.a = dtow.INVALID_INLINE_FILE_URL_SCHEME;
            dtovVarA.b = "downloading a file with an inlinefile scheme is not supported, use importFiles instead.";
            return eork.h(dtovVarA.a());
        }
        final ListenableFuture listenableFutureG = g(dtsdVar);
        int iA = dtqw.a(dtsdVar.f);
        if (iA == 0) {
            iA = 1;
        }
        if (duiv.a(this.a, this.b).d >= duiu.USE_CHECKSUM_ONLY.d) {
            ejwi ejwiVar = this.f;
            if (ejwiVar.g()) {
                listenableFutureI = j(dtqsVar.l, 0, iA);
            } else {
                listenableFutureI = eork.i(null);
            }
        }
        dvas dvasVarD = dvat.d(listenableFutureG, listenableFutureI);
        Callable callable = new Callable() { // from class: dunl
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String str2 = ((dtsh) eork.q(listenableFutureG)).c;
                dtrc dtrcVar = (dtrc) eork.q(listenableFutureI);
                if (dtrcVar != null) {
                    return duqq.b(str2, dtrcVar.e);
                }
                dtqs dtqsVar2 = dtqsVar;
                return (dtqsVar2.b & 32) != 0 ? duqq.b(str2, dtqsVar2.i) : str2;
            }
        };
        eoqg eoqgVar = eoqg.a;
        final ListenableFuture listenableFutureA = dvasVarD.a(callable, eoqgVar);
        eooz eoozVar = new eooz() { // from class: dunn
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                String str2 = (String) obj;
                int iA2 = dtqw.a(dtsdVar.f);
                if (iA2 == 0) {
                    iA2 = 1;
                }
                return this.a.k(iA2, str2, dtqsVar.g);
            }
        };
        Executor executor = this.l;
        final ListenableFuture listenableFutureK = eika.k(listenableFutureA, eoozVar, executor);
        final ListenableFuture listenableFuture = listenableFutureI;
        return dvaq.e(dvat.d(listenableFutureG, listenableFutureI, listenableFutureA, listenableFutureK).b(new eooy() { // from class: duno
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooy
            public final ListenableFuture a() {
                return eorv.a;
            }
        }, eoqgVar)).g(new eooz() { // from class: dunp
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                dtsh dtshVar = (dtsh) eork.q(listenableFutureG);
                final dtrc dtrcVar = (dtrc) eork.q(listenableFuture);
                final String str2 = (String) eork.q(listenableFutureA);
                final Uri uri = (Uri) eork.q(listenableFutureK);
                dtru dtruVarB = dtru.b(dtshVar.d);
                if (dtruVarB == null) {
                    dtruVarB = dtru.NONE;
                }
                final dtqs dtqsVar2 = dtqsVar;
                durt.d("%s: startDownload status %s for %s", "SharedFileManager", dtruVarB, dtqsVar2.d);
                int i3 = dtshVar.d;
                dtru dtruVarB2 = dtru.b(i3);
                if (dtruVarB2 == null) {
                    dtruVarB2 = dtru.NONE;
                }
                final dtrw dtrwVar2 = dtrwVar;
                final dunz dunzVar = this.a;
                if (dtruVarB2 == dtru.DOWNLOAD_COMPLETE) {
                    ejwi ejwiVar2 = dunzVar.g;
                    if (ejwiVar2.g()) {
                        duvp duvpVar = (duvp) ejwiVar2.c();
                        String str3 = dtrwVar2.c;
                        long j2 = dtqsVar2.j;
                        if (j2 <= 0) {
                            j2 = dtqsVar2.e;
                        }
                        duvpVar.i(str3, j2);
                    }
                    return eorv.a;
                }
                dtru dtruVarB3 = dtru.b(i3);
                if (dtruVarB3 == null) {
                    dtruVarB3 = dtru.NONE;
                }
                final evqe evqeVar2 = evqeVar;
                final List list2 = list;
                final int i4 = i2;
                final dtrk dtrkVar2 = dtrkVar;
                final String str4 = str;
                final long j3 = j;
                final int i5 = i;
                final dtsd dtsdVar2 = dtsdVar;
                return dtruVarB3 == dtru.DOWNLOAD_IN_PROGRESS ? eika.k(dunzVar.d.b(dtsdVar2.e, uri), new eooz() { // from class: duny
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.eooz
                    public final ListenableFuture a(Object obj2) {
                        ejwi ejwiVar3 = (ejwi) obj2;
                        boolean zG = ejwiVar3.g();
                        dunz dunzVar2 = dunzVar;
                        dtrw dtrwVar3 = dtrwVar2;
                        if (zG) {
                            dunzVar2.i(dtrwVar3, uri);
                            return (ListenableFuture) ejwiVar3.c();
                        }
                        evqe evqeVar3 = evqeVar2;
                        List list3 = list2;
                        int i6 = i4;
                        dtrk dtrkVar3 = dtrkVar2;
                        dtrc dtrcVar2 = dtrcVar;
                        dtqs dtqsVar3 = dtqsVar2;
                        String str5 = str4;
                        long j4 = j3;
                        int i7 = i5;
                        return dunzVar2.c(dtsdVar2, str2, i7, j4, str5, dtrwVar3, dtqsVar3, dtrcVar2, dtrkVar3, i6, list3, evqeVar3);
                    }
                }, dunzVar.l) : dunzVar.c(dtsdVar2, str2, i5, j3, str4, dtrwVar2, dtqsVar2, dtrcVar, dtrkVar2, i4, list2, evqeVar2);
            }
        }, executor).d(duoa.class, new eooz() { // from class: dunq
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                durt.h("%s: Start download called on file that doesn't exist. Key = %s!", "SharedFileManager", dtsdVar);
                this.a.b.a();
                dtov dtovVarA2 = dtox.a();
                dtovVarA2.a = dtow.SHARED_FILE_NOT_FOUND_ERROR;
                dtovVarA2.c = (duoa) obj;
                return eork.h(dtovVarA2.a());
            }
        }, executor);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void i(dtrw dtrwVar, Uri uri) {
        ejwi ejwiVar = this.g;
        if (ejwiVar.g()) {
            try {
                long jA = this.e.a(uri);
                if (jA > 0) {
                    ((duvp) ejwiVar.c()).i(dtrwVar.c, jA);
                }
            } catch (IOException unused) {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ListenableFuture j(final List list, final int i, final int i2) {
        if (i == list.size()) {
            return eork.i(null);
        }
        final dtrc dtrcVar = (dtrc) list.get(i);
        int iA = dtrb.a(dtrcVar.f);
        if (iA == 0) {
            iA = 1;
        }
        if (iA != 2) {
            return j(list, i + 1, i2);
        }
        dtsc dtscVar = (dtsc) dtsd.a.createBuilder();
        dtqk dtqkVar = dtrcVar.g;
        if (dtqkVar == null) {
            dtqkVar = dtqk.a;
        }
        String str = dtqkVar.c;
        dtscVar.copyOnWrite();
        dtsd dtsdVar = (dtsd) dtscVar.instance;
        str.getClass();
        dtsdVar.b |= 4;
        dtsdVar.e = str;
        dtscVar.copyOnWrite();
        dtsd dtsdVar2 = (dtsd) dtscVar.instance;
        dtsdVar2.f = i2 - 1;
        dtsdVar2.b |= 8;
        final dtsd dtsdVar3 = (dtsd) dtscVar.build();
        return eika.k(this.c.e(dtsdVar3), new eooz() { // from class: dunr
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                dunz dunzVar = this.a;
                dtsh dtshVar = (dtsh) obj;
                if (dtshVar != null) {
                    dtru dtruVarB = dtru.b(dtshVar.d);
                    if (dtruVarB == null) {
                        dtruVarB = dtru.NONE;
                    }
                    if (dtruVarB == dtru.DOWNLOAD_COMPLETE) {
                        dtsd dtsdVar4 = dtsdVar3;
                        Context context = dunzVar.a;
                        int iA2 = dtqw.a(dtsdVar4.f);
                        if (iA2 == 0) {
                            iA2 = 1;
                        }
                        if (duto.e(context, iA2, dtshVar.c, dtsdVar4.e, dunzVar.b, dunzVar.k, false) != null) {
                            return eork.i(dtrcVar);
                        }
                    }
                }
                return dunzVar.j(list, i + 1, i2);
            }
        }, this.l);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ListenableFuture k(int i, String str, String str2) {
        Uri uriE = duto.e(this.a, i, str, str2, this.b, this.k, false);
        if (uriE != null) {
            return eork.i(uriE);
        }
        durt.g("%s: Failed to get file uri!", "SharedFileManager");
        dtov dtovVarA = dtox.a();
        dtovVarA.a = dtow.UNABLE_TO_CREATE_FILE_URI_ERROR;
        return eork.h(dtovVarA.a());
    }
}
