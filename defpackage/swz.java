package defpackage;

import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.provider.Telephony;
import j$.time.Duration;
import j$.time.Instant;
import java.util.concurrent.CancellationException;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class swz extends fcyz implements fdat {
    int a;
    final /* synthetic */ sxe b;
    final /* synthetic */ Uri c;
    final /* synthetic */ String d;
    Object e;
    Object f;
    Object g;
    Object h;
    Object i;
    Object j;
    Object k;
    Object l;
    Object m;
    Object n;
    private /* synthetic */ Object o;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public swz(fcxy fcxyVar, sxe sxeVar, Uri uri, String str) {
        super(2, fcxyVar);
        this.b = sxeVar;
        this.c = uri;
        this.d = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((swz) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:13:0x0043 */
    /* JADX DEBUG: Multi-variable search result rejected for r5v1, resolved type: fdci */
    /* JADX DEBUG: Multi-variable search result rejected for r5v10, resolved type: fdci */
    /* JADX DEBUG: Multi-variable search result rejected for r5v15, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01d1 A[Catch: all -> 0x0043, Exception -> 0x0046, CancellationException -> 0x0049, TryCatch #2 {all -> 0x0043, blocks: (B:11:0x003e, B:44:0x01b4, B:46:0x01d1, B:48:0x01d7, B:50:0x01db, B:53:0x01e0, B:57:0x0209, B:59:0x0212, B:60:0x0217, B:62:0x021b, B:63:0x0220, B:65:0x0224, B:66:0x0229, B:67:0x0238, B:68:0x0239, B:69:0x0240, B:83:0x0256, B:84:0x025f, B:87:0x0262, B:41:0x0184), top: B:92:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0239 A[Catch: all -> 0x0043, Exception -> 0x0046, CancellationException -> 0x0049, TryCatch #2 {all -> 0x0043, blocks: (B:11:0x003e, B:44:0x01b4, B:46:0x01d1, B:48:0x01d7, B:50:0x01db, B:53:0x01e0, B:57:0x0209, B:59:0x0212, B:60:0x0217, B:62:0x021b, B:63:0x0220, B:65:0x0224, B:66:0x0229, B:67:0x0238, B:68:0x0239, B:69:0x0240, B:83:0x0256, B:84:0x025f, B:87:0x0262, B:41:0x0184), top: B:92:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x028e A[RETURN] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v13, types: [fdci, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v3 */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        elee eleeVar;
        swv swvVar;
        fcyh fcyhVarA;
        sxd sxdVar;
        fdjx fdjxVar;
        svy svyVar;
        fdci fdciVar;
        fdci fdciVar2;
        ebsu ebsuVarA;
        Object objA;
        Instant instant;
        swv swvVar2;
        Object obj2;
        Object obj3;
        swx swxVar;
        Object obj4;
        swy swyVar;
        swv swvVar3;
        fdpb fdpbVar;
        sxa sxaVar;
        swx swxVar2;
        fdci fdciVar3;
        svz svzVar;
        String str;
        Duration duration;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fdci fdciVar4 = 1;
        try {
            try {
                if (i != 0) {
                    if (i == 1) {
                        obj4 = this.n;
                        Object obj5 = this.m;
                        obj2 = this.l;
                        obj3 = this.k;
                        fdci fdciVar5 = (fdci) this.j;
                        fdciVar = (fdci) this.i;
                        swv swvVar4 = (swv) this.h;
                        svyVar = (svy) this.g;
                        elee eleeVar2 = (elee) this.f;
                        swxVar = (swx) this.e;
                        fdjxVar = (fdjx) this.o;
                        try {
                            fctl.b(obj);
                            objA = obj;
                            instant = obj5;
                            fdciVar4 = fdciVar5;
                            swvVar2 = swvVar4;
                            eleeVar = eleeVar2;
                            try {
                                ((fdci) obj4).a = objA;
                                fdciVar4.a = fdin.c(fdjxVar, eicg.a(fcyi.a), fdjz.b, new sxb(null, svyVar, (ParcelFileDescriptor) obj2, fdciVar));
                                swyVar = new swy(((svz) fdciVar.a).c);
                                obj3.getClass();
                                svz svzVar2 = (svz) fdciVar.a;
                                ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) obj3;
                                swvVar3 = swvVar2;
                                try {
                                    fdpbVar = new fdpb(new swu(swvVar2, parcelFileDescriptor, svzVar2.a, svzVar2.b, this.d, null));
                                    sxaVar = new sxa(fdciVar4, swyVar, this.b, this.c);
                                    this.o = swxVar;
                                    this.e = eleeVar;
                                    this.f = swvVar3;
                                    this.g = fdciVar;
                                    this.h = fdciVar4;
                                    this.i = instant;
                                    this.j = swyVar;
                                    this.k = null;
                                    this.l = null;
                                    this.m = null;
                                    this.n = null;
                                    this.a = 2;
                                    if (fdvt.h(fdpbVar, sxaVar, this) != fcylVar) {
                                        fdciVar2 = fdciVar;
                                        swxVar2 = swxVar;
                                        fdciVar3 = fdciVar4;
                                        Duration durationBetween = Duration.between(instant, this.b.d.f());
                                        durationBetween.getClass();
                                        swxVar2.c = durationBetween;
                                        swxVar2.b = swyVar.a();
                                        svzVar = (svz) fdciVar2.a;
                                        if (svzVar != null) {
                                        }
                                    }
                                } catch (Exception e) {
                                    e = e;
                                    fdciVar2 = fdciVar;
                                    throw new sxf(e, (svz) fdciVar2.a);
                                }
                            } catch (CancellationException e2) {
                                throw e2;
                            } catch (Exception e3) {
                                e = e3;
                            } catch (Throwable th) {
                                th = th;
                                swvVar = swvVar2;
                                fcyhVarA = eicg.a(fdmk.a);
                                sxdVar = new sxd(null, fdciVar4, swvVar, eleeVar);
                                this.o = th;
                                this.e = null;
                                this.f = null;
                                this.g = null;
                                this.h = null;
                                this.i = null;
                                this.j = null;
                                this.k = null;
                                this.l = null;
                                this.m = null;
                                this.n = null;
                                this.a = 4;
                                if (fdin.a(fcyhVarA, sxdVar, this) == fcylVar) {
                                }
                            }
                        } catch (CancellationException e4) {
                            throw e4;
                        } catch (Exception e5) {
                            e = e5;
                            fdciVar2 = fdciVar;
                        } catch (Throwable th2) {
                            th = th2;
                            fdciVar4 = fdciVar5;
                            swvVar = swvVar4;
                            eleeVar = eleeVar2;
                            fcyhVarA = eicg.a(fdmk.a);
                            sxdVar = new sxd(null, fdciVar4, swvVar, eleeVar);
                            this.o = th;
                            this.e = null;
                            this.f = null;
                            this.g = null;
                            this.h = null;
                            this.i = null;
                            this.j = null;
                            this.k = null;
                            this.l = null;
                            this.m = null;
                            this.n = null;
                            this.a = 4;
                            if (fdin.a(fcyhVarA, sxdVar, this) == fcylVar) {
                            }
                        }
                    } else {
                        if (i != 2) {
                            if (i == 3) {
                                sxg sxgVar = (sxg) this.o;
                                fctl.b(obj);
                                return sxgVar;
                            }
                            Throwable th3 = (Throwable) this.o;
                            fctl.b(obj);
                            throw th3;
                        }
                        swyVar = (swy) this.j;
                        instant = (Instant) this.i;
                        fdci fdciVar6 = (fdci) this.h;
                        fdciVar2 = (fdci) this.g;
                        swvVar3 = (swv) this.f;
                        eleeVar = (elee) this.e;
                        swxVar2 = (swx) this.o;
                        try {
                            fctl.b(obj);
                            fdciVar3 = fdciVar6;
                            Duration durationBetween2 = Duration.between(instant, this.b.d.f());
                            durationBetween2.getClass();
                            swxVar2.c = durationBetween2;
                            swxVar2.b = swyVar.a();
                            svzVar = (svz) fdciVar2.a;
                            if (svzVar != null) {
                                throw new NullPointerException("Null audioInfo");
                            }
                            swxVar2.a = svzVar;
                            svz svzVar3 = swxVar2.a;
                            if (svzVar3 != null && (str = swxVar2.b) != null && (duration = swxVar2.c) != null) {
                                sxg sxgVar2 = new sxg(svzVar3, str, duration);
                                fcyh fcyhVarA2 = eicg.a(fdmk.a);
                                sxc sxcVar = new sxc(null, fdciVar3, swvVar3, eleeVar);
                                this.o = sxgVar2;
                                this.e = null;
                                this.f = null;
                                this.g = null;
                                this.h = null;
                                this.i = null;
                                this.j = null;
                                this.a = 3;
                                if (fdin.a(fcyhVarA2, sxcVar, this) != fcylVar) {
                                    return sxgVar2;
                                }
                            }
                            StringBuilder sb = new StringBuilder();
                            if (swxVar2.a == null) {
                                sb.append(" audioInfo");
                            }
                            if (swxVar2.b == null) {
                                sb.append(" finalResult");
                            }
                            if (swxVar2.c == null) {
                                sb.append(" sessionDuration");
                            }
                            throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
                        } catch (Exception e6) {
                            e = e6;
                        }
                    }
                    throw new sxf(e, (svz) fdciVar2.a);
                }
                fctl.b(obj);
                fdjxVar = (fdjx) this.o;
                swx swxVar3 = new swx();
                eleeVar = new elee();
                sxe sxeVar = this.b;
                svyVar = (svy) sxeVar.b.b();
                swvVar = (swv) sxeVar.c.b();
                fdciVar = new fdci();
                fdci fdciVar7 = new fdci();
                try {
                    ParcelFileDescriptor[] parcelFileDescriptorArrCreatePipe = ParcelFileDescriptor.createPipe();
                    parcelFileDescriptorArrCreatePipe.getClass();
                    ParcelFileDescriptor parcelFileDescriptor2 = parcelFileDescriptorArrCreatePipe[0];
                    ParcelFileDescriptor parcelFileDescriptor3 = parcelFileDescriptorArrCreatePipe[1];
                    eleeVar.a(parcelFileDescriptor2);
                    eleeVar.a(parcelFileDescriptor3);
                    Instant instantF = sxeVar.d.f();
                    Uri uri = this.c;
                    String string = uri.toString();
                    string.getClass();
                    String string2 = Telephony.Mms.CONTENT_URI.toString();
                    string2.getClass();
                    boolean zT = fdgn.t(string, string2);
                    if (!sxeVar.e.a() || zT) {
                        ebsuVarA = ebsu.a("com.android.providers.telephony");
                    } else {
                        ebsuVarA = ebsu.c;
                        ebsuVarA.getClass();
                    }
                    this.o = fdjxVar;
                    this.e = swxVar3;
                    this.f = eleeVar;
                    this.g = svyVar;
                    this.h = swvVar;
                    this.i = fdciVar;
                    this.j = fdciVar7;
                    this.k = parcelFileDescriptor2;
                    this.l = parcelFileDescriptor3;
                    this.m = instantF;
                    this.n = fdciVar;
                    this.a = 1;
                    objA = fdin.a(eicg.a(svyVar.b), new svw(null, svyVar, uri, ebsuVarA), this);
                    if (objA != fcylVar) {
                        instant = instantF;
                        swvVar2 = swvVar;
                        fdciVar4 = fdciVar7;
                        obj2 = parcelFileDescriptor3;
                        obj3 = parcelFileDescriptor2;
                        swxVar = swxVar3;
                        obj4 = fdciVar;
                        ((fdci) obj4).a = objA;
                        fdciVar4.a = fdin.c(fdjxVar, eicg.a(fcyi.a), fdjz.b, new sxb(null, svyVar, (ParcelFileDescriptor) obj2, fdciVar));
                        swyVar = new swy(((svz) fdciVar.a).c);
                        obj3.getClass();
                        svz svzVar22 = (svz) fdciVar.a;
                        ParcelFileDescriptor parcelFileDescriptor4 = (ParcelFileDescriptor) obj3;
                        swvVar3 = swvVar2;
                        fdpbVar = new fdpb(new swu(swvVar2, parcelFileDescriptor4, svzVar22.a, svzVar22.b, this.d, null));
                        sxaVar = new sxa(fdciVar4, swyVar, this.b, this.c);
                        this.o = swxVar;
                        this.e = eleeVar;
                        this.f = swvVar3;
                        this.g = fdciVar;
                        this.h = fdciVar4;
                        this.i = instant;
                        this.j = swyVar;
                        this.k = null;
                        this.l = null;
                        this.m = null;
                        this.n = null;
                        this.a = 2;
                        if (fdvt.h(fdpbVar, sxaVar, this) != fcylVar) {
                        }
                    }
                } catch (CancellationException e7) {
                    throw e7;
                } catch (Exception e8) {
                    e = e8;
                    fdciVar2 = fdciVar;
                } catch (Throwable th4) {
                    th = th4;
                    fdciVar4 = fdciVar7;
                    fcyhVarA = eicg.a(fdmk.a);
                    sxdVar = new sxd(null, fdciVar4, swvVar, eleeVar);
                    this.o = th;
                    this.e = null;
                    this.f = null;
                    this.g = null;
                    this.h = null;
                    this.i = null;
                    this.j = null;
                    this.k = null;
                    this.l = null;
                    this.m = null;
                    this.n = null;
                    this.a = 4;
                    if (fdin.a(fcyhVarA, sxdVar, this) == fcylVar) {
                        return fcylVar;
                    }
                    throw th;
                }
            } catch (Throwable th5) {
                th = th5;
            }
            return fcylVar;
        } catch (CancellationException e9) {
            throw e9;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        swz swzVar = new swz(fcxyVar, this.b, this.c, this.d);
        swzVar.o = obj;
        return swzVar;
    }
}
