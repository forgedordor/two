package defpackage;

import android.content.Context;
import j$.time.Duration;
import java.io.File;
import java.io.IOException;
import java.util.UUID;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class aysi {
    public final fcsu b;
    public final fcsu c;
    public final fcsu d;
    public final Context e;
    public final fdjx f;
    public final fcsu g;
    public final ayrn h;
    public final aqlt i;
    public final fcsu j;
    public final fcsu k;
    public final fcsu l;
    public final fcsu m;
    public final ahzu n;
    private final aysl p;
    private final ariz q;
    private static final ekrg o = ekrg.c("com/google/android/apps/messaging/shared/datamodel/backup/DatabaseBackerUpper");
    public static final feav a = new feaz();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aysi(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, Context context, fdjx fdjxVar, fcsu fcsuVar4, aysl ayslVar, ayrn ayrnVar, aqlt aqltVar, ariz arizVar, fcsu fcsuVar5, fcsu fcsuVar6, ahzv ahzvVar, fcsu fcsuVar7, fcsu fcsuVar8) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        context.getClass();
        fdjxVar.getClass();
        fcsuVar4.getClass();
        ayrnVar.getClass();
        fcsuVar5.getClass();
        fcsuVar6.getClass();
        fcsuVar7.getClass();
        fcsuVar8.getClass();
        this.b = fcsuVar;
        this.c = fcsuVar2;
        this.d = fcsuVar3;
        this.e = context;
        this.f = fdjxVar;
        this.g = fcsuVar4;
        this.p = ayslVar;
        this.h = ayrnVar;
        this.i = aqltVar;
        this.q = arizVar;
        this.j = fcsuVar5;
        this.k = fcsuVar6;
        this.l = fcsuVar7;
        this.m = fcsuVar8;
        this.n = ahzvVar.a(o, null, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final File a(UUID uuid) {
        File dir = this.e.getDir("backup", 0);
        if (uuid != null) {
            File file = new File(new File(dir, uuid.toString()), "backup_db");
            if (file.exists()) {
                return file;
            }
        }
        File file2 = new File(dir, "backup_db");
        if (file2.exists()) {
            return file2;
        }
        this.n.k("Backup database file not found");
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00fe A[Catch: Exception -> 0x010c, TryCatch #1 {Exception -> 0x010c, blocks: (B:27:0x00f5, B:29:0x00fe, B:31:0x0108, B:30:0x0105), top: B:65:0x00f5 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0105 A[Catch: Exception -> 0x010c, TryCatch #1 {Exception -> 0x010c, blocks: (B:27:0x00f5, B:29:0x00fe, B:31:0x0108, B:30:0x0105), top: B:65:0x00f5 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(aytc aytcVar, UUID uuid, azva azvaVar, fcxy fcxyVar) throws Exception {
        aysf aysfVar;
        fdcg fdcgVar;
        int i;
        UUID uuid2;
        azva azvaVar2;
        fdci fdciVar;
        fdcg fdcgVar2;
        fdcg fdcgVar3;
        fdcg fdcgVar4;
        Object obj;
        aiaa aiaaVar;
        UUID uuid3 = uuid;
        azva azvaVar3 = azvaVar;
        if (fcxyVar instanceof aysf) {
            aysfVar = (aysf) fcxyVar;
            int i2 = aysfVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                aysfVar.c = i2 - Integer.MIN_VALUE;
            } else {
                aysfVar = new aysf(this, fcxyVar);
            }
        }
        aysf aysfVar2 = aysfVar;
        Object objB = aysfVar2.a;
        fcyl fcylVar = fcyl.a;
        int i3 = aysfVar2.c;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fdciVar = aysfVar2.j;
            fdcgVar4 = aysfVar2.i;
            fdcgVar3 = aysfVar2.h;
            fdcgVar2 = aysfVar2.g;
            fdcgVar = aysfVar2.f;
            azva azvaVar4 = aysfVar2.e;
            UUID uuid4 = aysfVar2.d;
            try {
                fctl.b(objB);
                azvaVar2 = azvaVar4;
                uuid2 = uuid4;
                try {
                    fdhu fdhuVar = (fdhu) objB;
                    aysl ayslVar = this.p;
                    Duration durationOfSeconds = Duration.ofSeconds(fdhi.h(fdhuVar.b), fdhi.d(r8));
                    durationOfSeconds.getClass();
                    File file = (File) fdhuVar.a;
                    long length = file.length() / 1000000;
                    int i4 = fdcgVar.a;
                    int i5 = fdcgVar2.a;
                    int i6 = fdcgVar3.a;
                    int i7 = fdcgVar4.a;
                    azvaVar2.getClass();
                    fdjx fdjxVar = ayslVar.b;
                    aysk ayskVar = new aysk(ayslVar, uuid2, durationOfSeconds, azvaVar2, length, i4, i5, i6, i7, null);
                    i = 3;
                } catch (Exception e) {
                    e = e;
                    i = 3;
                }
                try {
                    auvw.k(fdjxVar, null, null, ayskVar, 3);
                    obj = fdciVar.a;
                    if (obj != null) {
                        fdbq.c("metadata");
                        aiaaVar = null;
                    } else {
                        aiaaVar = (aiaa) obj;
                    }
                    return new aysb(file, aiaaVar);
                } catch (Exception e2) {
                    e = e2;
                    uuid3 = uuid2;
                    azvaVar3 = azvaVar2;
                    if (((arjg) this.m.b()).a()) {
                    }
                    throw e;
                }
            } catch (Exception e3) {
                e = e3;
                azvaVar3 = azvaVar4;
                uuid3 = uuid4;
                i = 3;
                if (((arjg) this.m.b()).a()) {
                }
                throw e;
            }
        }
        fctl.b(objB);
        aysl ayslVar2 = this.p;
        azvaVar3.getClass();
        ayss ayssVar = ayslVar2.a;
        auvw.k(ayssVar.b, null, null, new aysr(ayssVar, uuid3, azvaVar3, null), 3);
        try {
            fdcgVar = new fdcg();
            fdcg fdcgVar5 = new fdcg();
            fdcg fdcgVar6 = new fdcg();
            fdcg fdcgVar7 = new fdcg();
            fdci fdciVar2 = new fdci();
            ayrq ayrqVar = ayrq.a;
            try {
                aysg aysgVar = new aysg(this, aytcVar, uuid3, azvaVar3, fdciVar2, fdcgVar, fdcgVar5, fdcgVar6, fdcgVar7, null);
                aysfVar2.d = uuid3;
                aysfVar2.e = azvaVar3;
                aysfVar2.f = fdcgVar;
                aysfVar2.g = fdcgVar5;
                aysfVar2.h = fdcgVar6;
                aysfVar2.i = fdcgVar7;
                aysfVar2.j = fdciVar2;
                aysfVar2.c = 1;
                objB = ayrqVar.b("DatabaseBackerUpper#backup", aysgVar, aysfVar2);
                if (objB == fcylVar) {
                    return fcylVar;
                }
                uuid2 = uuid3;
                azvaVar2 = azvaVar3;
                fdciVar = fdciVar2;
                fdcgVar2 = fdcgVar5;
                fdcgVar3 = fdcgVar6;
                fdcgVar4 = fdcgVar7;
                fdhu fdhuVar2 = (fdhu) objB;
                aysl ayslVar3 = this.p;
                Duration durationOfSeconds2 = Duration.ofSeconds(fdhi.h(fdhuVar2.b), fdhi.d(r8));
                durationOfSeconds2.getClass();
                File file2 = (File) fdhuVar2.a;
                long length2 = file2.length() / 1000000;
                int i42 = fdcgVar.a;
                int i52 = fdcgVar2.a;
                int i62 = fdcgVar3.a;
                int i72 = fdcgVar4.a;
                azvaVar2.getClass();
                fdjx fdjxVar2 = ayslVar3.b;
                aysk ayskVar2 = new aysk(ayslVar3, uuid2, durationOfSeconds2, azvaVar2, length2, i42, i52, i62, i72, null);
                i = 3;
                auvw.k(fdjxVar2, null, null, ayskVar2, 3);
                obj = fdciVar.a;
                if (obj != null) {
                }
                return new aysb(file2, aiaaVar);
            } catch (Exception e4) {
                e = e4;
                i = 3;
            }
        } catch (Exception e5) {
            e = e5;
            i = 3;
            if (((arjg) this.m.b()).a()) {
            }
            throw e;
        }
        if (((arjg) this.m.b()).a()) {
            this.p.a(uuid3, azvaVar3, true != (e instanceof IllegalStateException) ? 2 : i, null);
        } else {
            e(uuid3, azvaVar3, e instanceof aysc ? ((aysc) e).a : e instanceof IllegalStateException ? i : 2, e instanceof aysd ? ((aysd) e).b : null);
        }
        throw e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(final aytd aytdVar, final aytc aytcVar, final boolean z, String str, final emng emngVar, final UUID uuid, final azva azvaVar) throws IOException {
        if (this.q.a() && ((((arjg) this.m.b()).a() && aytcVar.c.contains(emngVar)) || aytcVar.b.contains(str))) {
            this.n.h("[%s]: Table disabled via BackupParameters", emngVar.name());
            return;
        }
        ahzu ahzuVar = this.n;
        ahzuVar.h("[%s]: Writing Backup", emngVar.name());
        ahzuVar.i("[%s]: Backup time: [%s]ms", emngVar.name(), Long.valueOf(fdhi.g(ayrq.c("DatabaseBackerUpper::writeSingleBackupTable", new fdae() { // from class: ayrx
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() throws Exception {
                try {
                    aytdVar.b(aytcVar);
                } catch (Exception e) {
                    emng emngVar2 = emngVar;
                    aysi aysiVar = this;
                    if (!z) {
                        if (((arjg) aysiVar.m.b()).a()) {
                            throw new aysd(emngVar2, e);
                        }
                        throw e;
                    }
                    aysiVar.n.o(e, "[%s]: Failed to write to Backup, continuing.", emngVar2.name());
                    if (((arjg) aysiVar.m.b()).a()) {
                        aysiVar.e(uuid, azvaVar, 9, emngVar2);
                    }
                }
                return fctx.a;
            }
        }))));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object d(int i, fdae fdaeVar) {
        if (!((arjg) this.m.b()).a()) {
            return fdaeVar.invoke();
        }
        try {
            return fdaeVar.invoke();
        } catch (Exception e) {
            throw new ayse(i, e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(UUID uuid, azva azvaVar, int i, emng emngVar) {
        this.p.a(uuid, azvaVar, i, emngVar);
    }
}
