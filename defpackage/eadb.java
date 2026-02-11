package defpackage;

import android.content.pm.ApplicationInfo;
import android.net.Uri;
import android.os.StrictMode;
import android.util.Log;
import com.google.common.util.concurrent.ListenableFuture;
import j$.util.DesugarCollections;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.logging.Level;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class eadb implements Comparable {
    public static final eada a = new eada();
    public final dzyn c;
    public final String d;
    public final boolean g;
    public final boolean h;
    public final eafa j;
    private final Set k;
    public final String e = "";
    public final boolean f = false;
    public volatile eaez b = null;
    public final eadn i = new eadn();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eadb(dzyn dzynVar, String str, boolean z, boolean z2, Set set) {
        this.c = dzynVar;
        this.d = str;
        this.g = z;
        this.h = z2;
        this.k = set;
        this.j = new eafa(dzynVar, str, "", z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0194 A[Catch: all -> 0x028e, TryCatch #6 {all -> 0x028e, blocks: (B:8:0x000d, B:10:0x0014, B:12:0x001e, B:13:0x002e, B:15:0x0047, B:42:0x0190, B:44:0x0194, B:45:0x019f, B:46:0x01a6, B:48:0x01c7, B:50:0x01e0, B:51:0x01ef, B:17:0x0053, B:19:0x005b, B:21:0x0069, B:23:0x0087, B:24:0x0094, B:25:0x009c, B:27:0x011e, B:37:0x0169, B:38:0x016c, B:33:0x0145, B:40:0x016e), top: B:88:0x000d, outer: #2, inners: #1, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x019f A[Catch: all -> 0x028e, TRY_LEAVE, TryCatch #6 {all -> 0x028e, blocks: (B:8:0x000d, B:10:0x0014, B:12:0x001e, B:13:0x002e, B:15:0x0047, B:42:0x0190, B:44:0x0194, B:45:0x019f, B:46:0x01a6, B:48:0x01c7, B:50:0x01e0, B:51:0x01ef, B:17:0x0053, B:19:0x005b, B:21:0x0069, B:23:0x0087, B:24:0x0094, B:25:0x009c, B:27:0x011e, B:37:0x0169, B:38:0x016c, B:33:0x0145, B:40:0x016e), top: B:88:0x000d, outer: #2, inners: #1, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0206 A[Catch: all -> 0x0295, TryCatch #2 {, blocks: (B:5:0x0005, B:7:0x0009, B:52:0x01fd, B:54:0x0206, B:56:0x0211, B:58:0x0219, B:60:0x0221, B:68:0x0281, B:70:0x0285, B:72:0x028b, B:61:0x0238, B:63:0x0260, B:64:0x026c, B:66:0x0274, B:74:0x028f, B:75:0x0292, B:76:0x0293, B:8:0x000d, B:10:0x0014, B:12:0x001e, B:13:0x002e, B:15:0x0047, B:42:0x0190, B:44:0x0194, B:45:0x019f, B:46:0x01a6, B:48:0x01c7, B:50:0x01e0, B:51:0x01ef, B:17:0x0053, B:19:0x005b, B:21:0x0069, B:23:0x0087, B:24:0x0094, B:25:0x009c, B:27:0x011e, B:37:0x0169, B:38:0x016c, B:33:0x0145, B:40:0x016e), top: B:84:0x0005, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0285 A[Catch: all -> 0x0295, TryCatch #2 {, blocks: (B:5:0x0005, B:7:0x0009, B:52:0x01fd, B:54:0x0206, B:56:0x0211, B:58:0x0219, B:60:0x0221, B:68:0x0281, B:70:0x0285, B:72:0x028b, B:61:0x0238, B:63:0x0260, B:64:0x026c, B:66:0x0274, B:74:0x028f, B:75:0x0292, B:76:0x0293, B:8:0x000d, B:10:0x0014, B:12:0x001e, B:13:0x002e, B:15:0x0047, B:42:0x0190, B:44:0x0194, B:45:0x019f, B:46:0x01a6, B:48:0x01c7, B:50:0x01e0, B:51:0x01ef, B:17:0x0053, B:19:0x005b, B:21:0x0069, B:23:0x0087, B:24:0x0094, B:25:0x009c, B:27:0x011e, B:37:0x0169, B:38:0x016c, B:33:0x0145, B:40:0x016e), top: B:84:0x0005, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x028b A[Catch: all -> 0x0295, TryCatch #2 {, blocks: (B:5:0x0005, B:7:0x0009, B:52:0x01fd, B:54:0x0206, B:56:0x0211, B:58:0x0219, B:60:0x0221, B:68:0x0281, B:70:0x0285, B:72:0x028b, B:61:0x0238, B:63:0x0260, B:64:0x026c, B:66:0x0274, B:74:0x028f, B:75:0x0292, B:76:0x0293, B:8:0x000d, B:10:0x0014, B:12:0x001e, B:13:0x002e, B:15:0x0047, B:42:0x0190, B:44:0x0194, B:45:0x019f, B:46:0x01a6, B:48:0x01c7, B:50:0x01e0, B:51:0x01ef, B:17:0x0053, B:19:0x005b, B:21:0x0069, B:23:0x0087, B:24:0x0094, B:25:0x009c, B:27:0x011e, B:37:0x0169, B:38:0x016c, B:33:0x0145, B:40:0x016e), top: B:84:0x0005, inners: #6 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final eaez a() {
        eaez eaezVar;
        eabl eablVar;
        eabl eablVar2;
        String str;
        eaar eaarVar;
        eaez eaezVar2;
        eaez eaezVar3 = this.b;
        if (eaezVar3 != null) {
            return eaezVar3;
        }
        synchronized (this) {
            eaezVar = this.b;
            if (eaezVar == null) {
                StrictMode.ThreadPolicy threadPolicyAllowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
                try {
                    eafa eafaVar = this.j;
                    boolean z = eafaVar.e;
                    if (z || !dqyw.g(eafaVar.a.d)) {
                        dzyn dzynVar = eafaVar.a;
                        eaet eaetVarA = dzynVar.f.a(z);
                        eryd erydVar = eryd.FILE;
                        String str2 = eafaVar.c;
                        int iB = eaetVarA.b(erydVar, dzyc.b(str2));
                        if (iB != 0) {
                            eablVar2 = new eabl(null, new eaey(iB));
                        } else {
                            try {
                                str = eaetVarA.c;
                            } catch (Exception e) {
                                dzzk.a(Level.WARNING, eafaVar.a.e(), e, "Failed to read shared file for %s", eafaVar.c);
                                eablVar = new eabl(eaar.a, new eaey(3, 10));
                            }
                            if (str.isEmpty()) {
                                ejwi ejwiVar = (ejwi) dzynVar.g.get();
                                if (!ejwiVar.g()) {
                                    dzzk.b(Level.WARNING, dzynVar.e(), "Unable to get GMS application info, using defaults.", new Object[0]);
                                    eablVar = new eabl(eaar.a, new eaey(3, 7));
                                    eablVar2 = eablVar;
                                } else if (z) {
                                    int i = dqyw.a;
                                    str = ((ApplicationInfo) ejwiVar.c()).deviceProtectedDataDir;
                                } else {
                                    str = ((ApplicationInfo) ejwiVar.c()).dataDir;
                                }
                            }
                            String str3 = str + File.separator + eaetVarA.b;
                            eaaq eaaqVar = new eaaq(eaetVarA.a, str2, eafaVar.d);
                            Uri uriBuild = new Uri.Builder().scheme("file").appendEncodedPath(File.separator + str3 + File.separator + eaaqVar.a().toString()).build();
                            StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
                            StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskReads().build());
                            try {
                                try {
                                    try {
                                        eablVar2 = new eabl((eaar) dzynVar.c().c(uriBuild, new eaew()), new eaey(5, 2));
                                    } finally {
                                        StrictMode.setThreadPolicy(threadPolicy);
                                    }
                                } catch (evtj e2) {
                                    dzzk.a(Level.SEVERE, eafaVar.a.e(), e2, "Failed to parse snapshot from shared storage for %s", eafaVar.c);
                                    eablVar2 = new eabl(null, new eaey(9));
                                    eaarVar = eablVar2.a;
                                    if (eaarVar != null) {
                                    }
                                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                                    if (eaezVar2.a()) {
                                    }
                                    return eaezVar;
                                }
                            } catch (FileNotFoundException unused) {
                                dzzk.b(Level.INFO, eafaVar.a.e(), "Shared storage file not found for %s", eafaVar.c);
                                eablVar2 = new eabl(null, new eaey(8));
                                eaarVar = eablVar2.a;
                                if (eaarVar != null) {
                                }
                                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                                if (eaezVar2.a()) {
                                }
                                return eaezVar;
                            }
                        }
                        eaarVar = eablVar2.a;
                        if (eaarVar != null) {
                            eaer.b();
                            eaezVar2 = new eaez(eaarVar, eablVar2.b);
                        } else {
                            eaer.a();
                            try {
                                eaezVar2 = new eaez((eafc) eafaVar.a.c().c(eafaVar.b, echg.b(eafc.a)), new eaey(4, eablVar2.b.c));
                            } catch (IOException | RuntimeException unused2) {
                                dzzk.b(Level.INFO, eafaVar.a.e(), "Unable to retrieve flag snapshot for %s, using defaults.", eafaVar.c);
                                eaezVar2 = eafaVar.c() ? new eaez(eaar.a, new eaey(3, 16)) : new eaez(eafc.a, new eaey(3, 11));
                            }
                        }
                    } else {
                        eaezVar2 = new eaez(eafc.a, new eaey(3, 17));
                    }
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                    if (eaezVar2.a()) {
                        eaezVar = eaezVar2;
                        if (!this.h) {
                        }
                    } else {
                        dzyn dzynVar2 = this.c;
                        dzynVar2.f.c();
                        if (this.h || this.j.c() || !eaezVar2.b.isEmpty()) {
                            dzynVar2.e().execute(new Runnable() { // from class: eacm
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.lang.Runnable
                                public final void run() {
                                    eadb eadbVar = this.a;
                                    if (eadbVar.g) {
                                        dzyn dzynVar3 = eadbVar.c;
                                        if (dqyw.g(dzynVar3.d)) {
                                            eadb.a.b(dzynVar3);
                                            return;
                                        }
                                    }
                                    eadbVar.d();
                                }
                            });
                            ((each) dzynVar2.c).a(eaezVar2.c, this.k, "", this.d, false, false);
                            if (!this.e.equals("")) {
                                dzynVar2.e().execute(new Runnable() { // from class: eacn
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        final eadb eadbVar = this.a;
                                        dzyn dzynVar3 = eadbVar.c;
                                        ecjh ecjhVarA = eadt.a(dzynVar3);
                                        final String str4 = eadbVar.d;
                                        final ListenableFuture listenableFutureB = ecjhVarA.b(new ejvr() { // from class: eadq
                                            public final /* synthetic */ String b = "";

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            /* JADX DEBUG: Multi-variable search result rejected for r1v6, resolved type: V */
                                            /* JADX WARN: Multi-variable type inference failed */
                                            @Override // defpackage.ejvr
                                            public final Object apply(Object obj) {
                                                eabk eabkVar = (eabk) obj;
                                                int i2 = eadt.a;
                                                String str5 = str4;
                                                eabe eabeVar = eabe.a;
                                                str5.getClass();
                                                evub evubVar = eabkVar.b;
                                                if (evubVar.containsKey(str5)) {
                                                    eabeVar = (eabe) evubVar.get(str5);
                                                }
                                                String str6 = this.b;
                                                eabd eabdVar = (eabd) eabeVar.toBuilder();
                                                if (!DesugarCollections.unmodifiableList(((eabe) eabdVar.instance).c).contains(str6)) {
                                                    eabdVar.a(str6);
                                                }
                                                eabj eabjVar = (eabj) eabkVar.toBuilder();
                                                eabdVar.copyOnWrite();
                                                eabe eabeVar2 = (eabe) eabdVar.instance;
                                                eabeVar2.b |= 1;
                                                eabeVar2.d = str6;
                                                eabjVar.a(str5, (eabe) eabdVar.build());
                                                return (eabk) eabjVar.build();
                                            }
                                        }, dzynVar3.e());
                                        listenableFutureB.b(new Runnable() { // from class: eacl
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                try {
                                                    eork.q(listenableFutureB);
                                                } catch (Exception e3) {
                                                    Log.w("FlagStore", "Failed to store account on flag read for: " + eadbVar.d + " which may lead to stale flags.", e3);
                                                }
                                            }
                                        }, dzynVar3.e());
                                    }
                                });
                            }
                            if (this.j.c()) {
                                dzynVar2.e().execute(new Runnable() { // from class: eaco
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        eryd erydVar2 = eryd.FILE;
                                        eaea eaeaVar = new eaea() { // from class: eact
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.eaea
                                            public final boolean a(List list) {
                                                eada eadaVar = eadb.a;
                                                if (list == null || list.isEmpty()) {
                                                    return false;
                                                }
                                                Iterator it = list.iterator();
                                                boolean z2 = false;
                                                while (it.hasNext()) {
                                                    eadb[] eadbVarArrA = eadaVar.a((String) it.next());
                                                    if (eadbVarArrA != null) {
                                                        for (eadb eadbVar : eadbVarArrA) {
                                                            if (eadbVar.h) {
                                                                eaez eaezVar4 = eadbVar.b;
                                                                if (eaezVar4 != null && (eaezVar4.a || eaezVar4.b())) {
                                                                    synchronized (eadbVar) {
                                                                        eaez eaezVar5 = eadbVar.b;
                                                                        if (eaezVar5 != null && (eaezVar5.a || eaezVar5.b())) {
                                                                            eadbVar.b = null;
                                                                            eadbVar.i.b();
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                z2 = true;
                                                            }
                                                        }
                                                    }
                                                }
                                                return z2;
                                            }
                                        };
                                        final eadb eadbVar = this.a;
                                        boolean z2 = eadbVar.h;
                                        dzyn dzynVar3 = eadbVar.c;
                                        final ListenableFuture listenableFutureA = dzynVar3.h.a(erydVar2, z2, eaeaVar);
                                        listenableFutureA.b(new Runnable() { // from class: eacu
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                try {
                                                    eork.q(listenableFutureA);
                                                } catch (Exception e3) {
                                                    Log.w("FlagStore", "Failed to register flag update listener on flag read for: " + eadbVar.d + " which may lead to stale flags.", e3);
                                                }
                                            }
                                        }, dzynVar3.e());
                                    }
                                });
                            }
                            eaezVar = eaezVar2;
                            if (!this.h || !eaezVar.a()) {
                                this.b = eaezVar;
                            }
                        } else {
                            dzynVar2.e().execute(new Runnable() { // from class: eack
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.a.b();
                                }
                            });
                            eaezVar = new eaez(eafc.a, eaezVar2.f);
                            if (!this.h) {
                                this.b = eaezVar;
                            }
                        }
                    }
                } catch (Throwable th) {
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                    throw th;
                }
            }
        }
        return eaezVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b() {
        final eafa eafaVar = this.j;
        final ListenableFuture listenableFutureA = eafaVar.a(this.e);
        eooz eoozVar = new eooz() { // from class: eacr
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                return eafaVar.b((eafc) obj);
            }
        };
        dzyn dzynVar = this.c;
        eooq.g(listenableFutureA, eoozVar, dzynVar.e()).b(new Runnable() { // from class: eacs
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                this.a.c(listenableFutureA);
            }
        }, dzynVar.e());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002d A[Catch: CancellationException -> 0x0067, CancellationException | ExecutionException -> 0x0069, TryCatch #3 {CancellationException | ExecutionException -> 0x0069, blocks: (B:2:0x0000, B:4:0x0016, B:12:0x0023, B:14:0x002d, B:16:0x0039, B:20:0x0040, B:22:0x0049, B:6:0x001a, B:26:0x0066), top: B:35:0x0000 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* synthetic */ void c(ListenableFuture listenableFuture) {
        eaez eaezVar;
        try {
            eafc eafcVar = (eafc) eork.q(listenableFuture);
            eaez eaezVar2 = new eaez(eafcVar, new eaey(6, 2));
            boolean z = this.h;
            if (z || (eaezVar = this.b) == null) {
                synchronized (this) {
                    if (!z) {
                        eaezVar = this.b;
                        if (eaezVar != null) {
                            if (!ekmi.m(eaezVar.e, eaezVar2.e)) {
                                eaep eaepVar = (eaep) this.c.e.get();
                                if (eaepVar != null) {
                                    eaepVar.a();
                                    return;
                                }
                                return;
                            }
                        }
                    }
                    this.b = eaezVar2;
                }
            } else if (!ekmi.m(eaezVar.e, eaezVar2.e)) {
            }
            this.i.b();
            if (this.h) {
                dzyn dzynVar = this.c;
                eooh.f(dzynVar.b().a(eafcVar.c), Throwable.class, new ejvr() { // from class: eacp
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejvr
                    public final Object apply(Object obj) {
                        Log.w("FlagStore", "Failed to commit to updated flags for ".concat(String.valueOf(this.a.d)), (Throwable) obj);
                        return null;
                    }
                }, dzynVar.e());
            }
        } catch (CancellationException | ExecutionException e) {
            if (e.getCause() instanceof SecurityException) {
                return;
            }
            Log.w("FlagStore", "Unable to update local snapshot for " + this.d + ", may result in stale flags.", e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return this.e.compareTo((String) obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d() {
        ListenableFuture listenableFutureA;
        dzzr dzzrVar;
        eaez eaezVarA = a();
        String str = eaezVarA.b;
        dzyn dzynVar = this.c;
        eaet eaetVarA = dzynVar.f.a(this.g);
        if (eaetVarA.e) {
            if (ejwk.c(str) && !eaetVarA.d) {
                ListenableFuture listenableFuture = eorv.a;
                return;
            }
            dzzn dzznVar = (dzzn) dzzs.a.createBuilder();
            eaey eaeyVar = eaezVarA.f;
            if (eaeyVar.a) {
                dzzrVar = dzzr.a;
            } else {
                dzzo dzzoVar = (dzzo) dzzr.a.createBuilder();
                int i = eaeyVar.b;
                dzzoVar.copyOnWrite();
                dzzr dzzrVar2 = (dzzr) dzzoVar.instance;
                dzzrVar2.c = dzzq.a(i);
                dzzrVar2.b |= 1;
                int i2 = eaeyVar.c;
                dzzoVar.copyOnWrite();
                dzzr dzzrVar3 = (dzzr) dzzoVar.instance;
                dzzrVar3.d = dzzp.a(i2);
                dzzrVar3.b |= 2;
                dzzrVar = (dzzr) dzzoVar.build();
            }
            dzznVar.copyOnWrite();
            dzzs dzzsVar = (dzzs) dzznVar.instance;
            dzzrVar.getClass();
            dzzsVar.d = dzzrVar;
            dzzsVar.b |= 2;
            if (!ejwk.c(str)) {
                dzznVar.copyOnWrite();
                dzzs dzzsVar2 = (dzzs) dzznVar.instance;
                str.getClass();
                dzzsVar2.b |= 1;
                dzzsVar2.c = str;
            }
            if (eaetVarA.d) {
                String str2 = this.d;
                dzznVar.copyOnWrite();
                dzzs dzzsVar3 = (dzzs) dzznVar.instance;
                str2.getClass();
                dzzsVar3.b |= 4;
                dzzsVar3.e = str2;
            }
            listenableFutureA = dzynVar.b().b((dzzs) dzznVar.build());
        } else {
            if (ejwk.c(str)) {
                ListenableFuture listenableFuture2 = eorv.a;
                return;
            }
            listenableFutureA = dzynVar.b().a(str);
        }
        eooh.g(listenableFutureA, eaab.class, new eooz() { // from class: eacq
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                int i3 = ((eaab) obj).a;
                if (i3 == 29501 || i3 == 29537 || i3 == 29538 || i3 == 29539 || i3 == 29540 || i3 == 29541 || i3 == 29542 || i3 == 29543 || i3 == 29544) {
                    eadb eadbVar = this.a;
                    if (!eadbVar.j.c()) {
                        eadbVar.b();
                    }
                }
                return eorv.a;
            }
        }, dzynVar.e());
    }
}
