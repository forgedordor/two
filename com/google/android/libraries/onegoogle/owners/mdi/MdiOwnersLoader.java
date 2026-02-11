package com.google.android.libraries.onegoogle.owners.mdi;

import android.accounts.Account;
import android.content.Context;
import android.util.Log;
import com.google.android.libraries.onegoogle.owners.mdi.MdiNotAvailableException;
import com.google.android.libraries.onegoogle.owners.mdi.MdiOwnersLoader;
import com.google.common.util.concurrent.ListenableFuture;
import defpackage.a;
import defpackage.dcff;
import defpackage.dvdg;
import defpackage.dvgy;
import defpackage.dyqf;
import defpackage.dyws;
import defpackage.dyyi;
import defpackage.dyyl;
import defpackage.dyyq;
import defpackage.efvo;
import defpackage.efvq;
import defpackage.efvx;
import defpackage.efvz;
import defpackage.efwe;
import defpackage.efwh;
import defpackage.efwk;
import defpackage.eika;
import defpackage.ejvr;
import defpackage.ejwi;
import defpackage.ejwl;
import defpackage.ejwt;
import defpackage.eooz;
import defpackage.eoqg;
import defpackage.eoqi;
import defpackage.eoro;
import defpackage.eorp;
import defpackage.eorq;
import defpackage.eotd;
import defpackage.eucu;
import defpackage.euda;
import defpackage.evsx;
import defpackage.evsy;
import defpackage.evsz;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class MdiOwnersLoader {
    public final dvdg a;
    public final dyyl b;
    private final ejwi c;
    private final String d;

    /* compiled from: PG */
    public static class MdiException extends Exception {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public MdiException(String str) {
            super(str);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public MdiOwnersLoader(Context context, dvdg dvdgVar, dyyl dyylVar, ejwi ejwiVar) {
        this.a = dvdgVar;
        this.b = dyylVar;
        this.c = ejwiVar;
        this.d = context.getPackageName();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ListenableFuture a(final ejvr ejvrVar) {
        return eika.k(this.b.a(), new eooz() { // from class: dzai
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                final List list = (List) obj;
                final ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (true) {
                    final MdiOwnersLoader mdiOwnersLoader = this.a;
                    if (!it.hasNext()) {
                        return eika.a(arrayList).a(new Callable() { // from class: dzah
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                List list2 = list;
                                int size = list2.size();
                                ekfw ekfwVarD = ekgb.d(size);
                                for (int i = 0; i < size; i++) {
                                    List list3 = arrayList;
                                    MdiOwnersLoader mdiOwnersLoader2 = mdiOwnersLoader;
                                    dyyq dyyqVarM = dyys.m();
                                    dyyqVarM.b(((Account) list2.get(i)).name);
                                    mdiOwnersLoader2.b(dyyqVarM, (ListenableFuture) list3.get(i));
                                    ekfwVarD.h(dyyqVarM.a());
                                }
                                return ekfwVarD.g();
                            }
                        }, eoqg.a);
                    }
                    arrayList.add((ListenableFuture) ejvrVar.apply(mdiOwnersLoader.a.a((Account) it.next())));
                }
            }
        }, eoqg.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r14v18, resolved type: V */
    /* JADX DEBUG: Multi-variable search result rejected for r14v24, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r4v7, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r5v22, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r5v27, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01b8 A[Catch: all -> 0x0070, TryCatch #0 {all -> 0x0070, blocks: (B:3:0x000d, B:4:0x0019, B:6:0x001f, B:17:0x0061, B:18:0x0065, B:20:0x0069, B:27:0x0079, B:29:0x0081, B:30:0x008a, B:32:0x0096, B:33:0x0098, B:35:0x00a2, B:39:0x00d5, B:43:0x00ec, B:44:0x00f1, B:46:0x00f9, B:48:0x0108, B:50:0x010c, B:52:0x0115, B:54:0x0119, B:56:0x0122, B:57:0x0124, B:58:0x0129, B:60:0x012f, B:62:0x0133, B:63:0x013b, B:64:0x0142, B:66:0x014a, B:76:0x0174, B:73:0x0162, B:74:0x0168, B:75:0x016e, B:78:0x017a, B:80:0x0182, B:82:0x0186, B:83:0x018b, B:84:0x018c, B:85:0x0190, B:86:0x0191, B:87:0x0198, B:89:0x019a, B:90:0x01a5, B:9:0x0030, B:13:0x0047, B:15:0x0056, B:16:0x0059, B:91:0x01a6, B:93:0x01b8, B:98:0x01cb, B:99:0x01d5, B:100:0x01d6, B:101:0x01e0, B:102:0x01e1), top: B:107:0x000d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(dyyq dyyqVar, ListenableFuture listenableFuture) {
        dcff dcffVar;
        boolean z;
        ejwl.l(listenableFuture.isDone());
        String strA = "OK";
        try {
            try {
                int i = eorq.a;
                int i2 = eorp.a;
                Iterator it = eoro.b.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        ejwl.f(!RuntimeException.class.isAssignableFrom(MdiException.class), "Futures.getChecked exception type (%s) must not be a RuntimeException", MdiException.class);
                        try {
                            eorq.a(MdiException.class, new Exception());
                            z = true;
                        } catch (Throwable unused) {
                            z = false;
                        }
                        ejwl.f(z, "Futures.getChecked exception type (%s) must be an accessible class with an accessible constructor whose parameters (if any) must be of type String and/or Throwable", MdiException.class);
                        Set set = eoro.b;
                        if (set.size() > 1000) {
                            set.clear();
                        }
                        set.add(new WeakReference(MdiException.class));
                    } else if (MdiException.class.equals(((WeakReference) it.next()).get())) {
                        break;
                    }
                }
                try {
                    eucu eucuVar = (eucu) listenableFuture.get();
                    if (eucuVar == null) {
                        strA = "Absent";
                        dyyqVar.i(false);
                    } else if (eucuVar.b.size() <= 0) {
                        Log.w("OneGoogle", "GetPeopleResponse contains no persons");
                        strA = "NoPerson";
                    } else {
                        efvz efvzVar = ((euda) eucuVar.b.get(0)).c;
                        if (efvzVar == null) {
                            efvzVar = efvz.a;
                        }
                        if (efvzVar.e.size() > 0) {
                            efwk efwkVar = (efwk) efvzVar.e.get(0);
                            ((dyyi) dyyqVar).d = efwkVar.c;
                            evsx evsxVar = efwkVar.d;
                            evsy evsyVar = efwk.a;
                            dyyqVar.h(new evsz(evsxVar, evsyVar).contains(efwe.GOOGLE_ONE_USER));
                            ((dyyi) dyyqVar).h = true != new evsz(efwkVar.d, evsyVar).contains(efwe.GOOGLE_FAMILY_CHILD_USER) ? 3 : 2;
                            ((dyyi) dyyqVar).g = true != new evsz(efwkVar.d, evsyVar).contains(efwe.GOOGLE_APPS_USER) ? 3 : 2;
                        }
                        if (efvzVar.g.size() > 0) {
                            efvx efvxVar = (efvx) efvzVar.g.get(0);
                            int i3 = efvxVar.b;
                            ((dyyi) dyyqVar).a = (i3 & 2) != 0 ? efvxVar.c : null;
                            ((dyyi) dyyqVar).b = (i3 & 64) != 0 ? efvxVar.d : null;
                            ((dyyi) dyyqVar).c = (i3 & 128) != 0 ? efvxVar.e : null;
                        }
                        efwh efwhVarA = dvgy.a(eucuVar);
                        if (efwhVarA != null) {
                            if (efwhVarA.e) {
                                ((dyyi) dyyqVar).f = efwhVarA.d;
                            } else {
                                ((dyyi) dyyqVar).e = efwhVarA.d;
                            }
                        }
                        if (efvzVar.i.size() == 1) {
                            int iA = efvo.a(((efvq) efvzVar.i.get(0)).b);
                            if (iA == 0 || iA == 1) {
                                ((dyyi) dyyqVar).i = 1;
                            } else if (iA == 2) {
                                ((dyyi) dyyqVar).i = 2;
                            } else if (iA != 4) {
                                ((dyyi) dyyqVar).i = 4;
                            } else {
                                ((dyyi) dyyqVar).i = 3;
                            }
                        }
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    throw eorq.a(MdiException.class, e);
                } catch (ExecutionException e2) {
                    Throwable cause = e2.getCause();
                    if (cause instanceof Error) {
                        throw new eoqi((Error) cause);
                    }
                    if (!(cause instanceof RuntimeException)) {
                        throw eorq.a(MdiException.class, cause);
                    }
                    throw new eotd(cause);
                }
            } catch (Throwable th) {
                ((dyws) ((ejwt) this.c).a).b("OK", this.d);
                throw th;
            }
        } catch (MdiException e3) {
            e = e3;
            Throwable cause2 = e.getCause();
            strA = dyqf.a(cause2);
            dcffVar = (dcff) dyqf.b(cause2, dcff.class);
            if (dcffVar != null) {
                int iA2 = dcffVar.a();
                strA = a.g(iA2, "ApiException-");
                if (iA2 == 17) {
                    throw new ExecutionException(new MdiNotAvailableException.ApiNotConnectedException(cause2));
                }
                if (iA2 == 10) {
                    throw new ExecutionException(new MdiNotAvailableException.DeveloperErrorException(cause2));
                }
            }
            Log.w("OneGoogle", String.format("Failed to load profile data. exception: %s", strA));
            ((dyws) ((ejwt) this.c).a).b(strA, this.d);
        } catch (eotd e4) {
            e = e4;
            Throwable cause22 = e.getCause();
            strA = dyqf.a(cause22);
            dcffVar = (dcff) dyqf.b(cause22, dcff.class);
            if (dcffVar != null) {
            }
            Log.w("OneGoogle", String.format("Failed to load profile data. exception: %s", strA));
            ((dyws) ((ejwt) this.c).a).b(strA, this.d);
        }
        ((dyws) ((ejwt) this.c).a).b(strA, this.d);
    }
}
