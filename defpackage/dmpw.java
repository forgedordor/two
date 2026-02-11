package defpackage;

import android.content.Context;
import android.hardware.Camera;
import android.media.MediaActionSound;
import android.net.Uri;
import j$.util.Optional;
import java.io.Closeable;
import java.io.OutputStream;
import java.util.concurrent.Executor;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dmpw {
    public static final dogz a = dogz.a;
    public final fdjx b;
    public final dolm c;
    public final dmiv d;
    public final bbf e;
    public final MediaActionSound f;
    public final vun g;
    private final Context h;
    private final Executor i;
    private final Executor j;
    private final dndk k;
    private final fctc l;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dmpw(Context context, Executor executor, Executor executor2, fdjx fdjxVar, Optional optional, dndk dndkVar, dolm dolmVar, dmiv dmivVar) {
        this.h = context;
        this.i = executor;
        this.j = executor2;
        this.b = fdjxVar;
        this.k = dndkVar;
        this.c = dolmVar;
        this.d = dmivVar;
        bax baxVar = new bax();
        baxVar.i(executor2);
        this.e = baxVar.b();
        this.g = (vun) fdct.b(optional);
        this.f = new MediaActionSound();
        this.l = fctd.a(new fdae() { // from class: dmpo
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                dmpw dmpwVar = this.a;
                return fdil.d(dmpwVar.b, null, null, new dmps(dmpwVar, null), 3);
            }
        });
        d().z();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final fdlr d() {
        return (fdlr) this.l.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final dmbx a(azg azgVar, int i) {
        int i2;
        dmbu dmbuVar = dmbu.a;
        Integer numB = azgVar.b();
        int i3 = 3;
        if (numB != null && numB.intValue() == 1) {
            i2 = 3;
            i3 = 2;
        } else if (numB != null && numB.intValue() == 0) {
            i2 = 3;
        } else {
            i2 = 3;
            i3 = 1;
        }
        return new dmbx(dmbuVar, i3, true != dpgx.f(this.h) ? i2 : 2, false, Integer.valueOf(i), null, 32);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:56:? */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x011f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Type inference failed for: r15v0, types: [dmpw] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(azg azgVar, int i, fcxy fcxyVar) throws Throwable {
        dmpt dmptVar;
        azg azgVar2;
        int i2;
        azg azgVar3;
        int i3;
        Object objE;
        Object obj;
        Closeable closeable;
        Throwable th;
        Closeable closeable2;
        int i4;
        Object obj2;
        ?? r3;
        if (fcxyVar instanceof dmpt) {
            dmptVar = (dmpt) fcxyVar;
            int i5 = dmptVar.f;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                dmptVar.f = i5 - Integer.MIN_VALUE;
            } else {
                dmptVar = new dmpt(this, fcxyVar);
            }
        }
        dmpt dmptVar2 = dmptVar;
        Object objA = dmptVar2.d;
        fcyl fcylVar = fcyl.a;
        int i6 = dmptVar2.f;
        if (i6 == 0) {
            fctl.b(objA);
            fdap fdapVar = new fdap() { // from class: dmpp
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj3) {
                    MediaActionSound mediaActionSound = (MediaActionSound) obj3;
                    dogz dogzVar = dmpw.a;
                    mediaActionSound.getClass();
                    mediaActionSound.play(0);
                    return fctx.a;
                }
            };
            azgVar2 = azgVar;
            dmptVar2.g = azgVar2;
            i2 = i;
            dmptVar2.c = i2;
            dmptVar2.f = 1;
            if (c(fdapVar, dmptVar2) != fcylVar) {
            }
        }
        if (i6 != 1) {
            if (i6 == 2) {
                i3 = dmptVar2.c;
                azgVar3 = dmptVar2.g;
                fctl.b(objA);
                dndk dndkVar = this.k;
                Uri uri = (Uri) objA;
                dmptVar2.g = azgVar3;
                dmptVar2.a = uri;
                dmptVar2.c = i3;
                dmptVar2.f = 3;
                objE = dndkVar.e(uri, dmptVar2);
                if (objE != fcylVar) {
                    obj = uri;
                    objA = objE;
                    closeable = (Closeable) objA;
                    dmptVar2.g = azgVar3;
                    dmptVar2.a = obj;
                    dmptVar2.b = closeable;
                    dmptVar2.c = i3;
                    dmptVar2.f = 4;
                    fdiu fdiuVar = new fdiu(fcym.c(dmptVar2), 1);
                    fdiuVar.B();
                    bbf bbfVar = this.e;
                    baz bazVar = new baz();
                    bazVar.a(fdbq.f(azgVar3, azg.a));
                    bbfVar.s(new bbb((OutputStream) closeable, bazVar), this.i, new dmpq(this, azgVar3, i3, fdiuVar));
                    objA = fdiuVar.m();
                    if (objA != fcylVar) {
                    }
                }
            }
            if (i6 != 3) {
                if (i6 != 4) {
                    if (i6 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    fctl.b(objA);
                    return objA;
                }
                int i7 = dmptVar2.c;
                r3 = dmptVar2.b;
                Object obj3 = dmptVar2.a;
                azgVar3 = dmptVar2.g;
                try {
                    fctl.b(objA);
                    i4 = i7;
                    obj2 = obj3;
                    r3 = r3;
                    fczl.a(r3, null);
                    fcyh fcyhVarHE = this.b.hE();
                    dmpu dmpuVar = new dmpu(this, (Uri) obj2, azgVar3, i4, null);
                    dmptVar2.g = null;
                    dmptVar2.a = null;
                    dmptVar2.b = null;
                    dmptVar2.f = 5;
                    Object objA2 = fdin.a(fcyhVarHE, dmpuVar, dmptVar2);
                    return objA2 != fcylVar ? fcylVar : objA2;
                } catch (Throwable th2) {
                    th = th2;
                    closeable2 = r3;
                    try {
                        throw th;
                    } catch (Throwable th3) {
                        fczl.a(closeable2, th);
                        throw th3;
                    }
                }
            }
            i3 = dmptVar2.c;
            obj = dmptVar2.a;
            azgVar3 = dmptVar2.g;
            fctl.b(objA);
            closeable = (Closeable) objA;
            try {
                dmptVar2.g = azgVar3;
                dmptVar2.a = obj;
                dmptVar2.b = closeable;
                dmptVar2.c = i3;
                dmptVar2.f = 4;
                fdiu fdiuVar2 = new fdiu(fcym.c(dmptVar2), 1);
                fdiuVar2.B();
                bbf bbfVar2 = this.e;
                baz bazVar2 = new baz();
                bazVar2.a(fdbq.f(azgVar3, azg.a));
                bbfVar2.s(new bbb((OutputStream) closeable, bazVar2), this.i, new dmpq(this, azgVar3, i3, fdiuVar2));
                objA = fdiuVar2.m();
                if (objA != fcylVar) {
                    Object obj4 = obj;
                    i4 = i3;
                    obj2 = obj4;
                    r3 = closeable;
                    fczl.a(r3, null);
                    fcyh fcyhVarHE2 = this.b.hE();
                    dmpu dmpuVar2 = new dmpu(this, (Uri) obj2, azgVar3, i4, null);
                    dmptVar2.g = null;
                    dmptVar2.a = null;
                    dmptVar2.b = null;
                    dmptVar2.f = 5;
                    Object objA22 = fdin.a(fcyhVarHE2, dmpuVar2, dmptVar2);
                    if (objA22 != fcylVar) {
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                closeable2 = closeable;
                throw th;
            }
        }
        int i8 = dmptVar2.c;
        azg azgVar4 = dmptVar2.g;
        fctl.b(objA);
        i2 = i8;
        azgVar2 = azgVar4;
        dmptVar2.g = azgVar2;
        dmptVar2.c = i2;
        dmptVar2.f = 2;
        objA = fdin.a(this.b.hE(), new dmpr(this, null), dmptVar2);
        if (objA != fcylVar) {
            azgVar3 = azgVar2;
            i3 = i2;
            dndk dndkVar2 = this.k;
            Uri uri2 = (Uri) objA;
            dmptVar2.g = azgVar3;
            dmptVar2.a = uri2;
            dmptVar2.c = i3;
            dmptVar2.f = 3;
            objE = dndkVar2.e(uri2, dmptVar2);
            if (objE != fcylVar) {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(fdap fdapVar, fcxy fcxyVar) throws Throwable {
        dmpv dmpvVar;
        Camera.CameraInfo cameraInfo;
        if (fcxyVar instanceof dmpv) {
            dmpvVar = (dmpv) fcxyVar;
            int i = dmpvVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dmpvVar.c = i - Integer.MIN_VALUE;
            } else {
                dmpvVar = new dmpv(this, fcxyVar);
            }
        }
        Object obj = dmpvVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dmpvVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            fcvy it = fddu.r(0, Camera.getNumberOfCameras()).iterator();
            while (((fddp) it).a) {
                int iA = it.a();
                try {
                    cameraInfo = new Camera.CameraInfo();
                    Camera.getCameraInfo(iA, cameraInfo);
                } catch (RuntimeException unused) {
                }
                if (!cameraInfo.canDisableShutterSound) {
                    fdlr fdlrVarD = d();
                    dmpvVar.d = (dmpp) fdapVar;
                    dmpvVar.c = 1;
                    if (fdlrVarD.o(dmpvVar) == fcylVar) {
                        return fcylVar;
                    }
                }
            }
            return fctx.a;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        fdapVar = dmpvVar.d;
        fctl.b(obj);
        fdapVar.invoke(this.f);
        return fctx.a;
    }
}
