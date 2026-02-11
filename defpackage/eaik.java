package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class eaik extends fcmy {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eaik(fbnd fbndVar, fbnc fbncVar) {
        super(fbndVar, fbncVar);
        fbncVar.getClass();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcrn
    public final /* bridge */ /* synthetic */ fcrn a(fbnd fbndVar, fbnc fbncVar) {
        return new eaik(fbndVar, fbncVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(eahh eahhVar, fbrg fbrgVar, fcxy fcxyVar) throws Throwable {
        eaii eaiiVar;
        if (fcxyVar instanceof eaii) {
            eaiiVar = (eaii) fcxyVar;
            int i = eaiiVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                eaiiVar.c = i - Integer.MIN_VALUE;
            } else {
                eaiiVar = new eaii(this, fcxyVar);
            }
        }
        eaii eaiiVar2 = eaiiVar;
        Object objB = eaiiVar2.a;
        fcyl fcylVar = fcyl.a;
        int i2 = eaiiVar2.c;
        if (i2 == 0) {
            fctl.b(objB);
            fbnd fbndVar = this.a;
            fbrk fbrkVarA = eaih.b;
            if (fbrkVarA == null) {
                synchronized (eaih.class) {
                    fbrkVarA = eaih.b;
                    if (fbrkVarA == null) {
                        fbrh fbrhVarA = fbrk.a();
                        fbrhVarA.c = fbrj.UNARY;
                        fbrhVarA.d = fbrk.c("com.google.android.libraries.photos.share.apiservice.proto.PhotosMediaShareService", "CreateLinkSharedAlbum");
                        fbrhVarA.b();
                        eahh eahhVar2 = eahh.a;
                        evrr evrrVar = fcrj.a;
                        fbrhVarA.a = new fcrh(eahhVar2);
                        fbrhVarA.b = new fcrh(eahj.a);
                        fbrkVarA = fbrhVarA.a();
                        eaih.b = fbrkVarA;
                    }
                }
            }
            fbnc fbncVar = this.b;
            eaiiVar2.c = 1;
            objB = fcnh.b(fbndVar, fbrkVarA, eahhVar, fbncVar, fbrgVar, eaiiVar2);
            if (objB == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objB);
        }
        objB.getClass();
        return objB;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(eaha eahaVar, fbrg fbrgVar, fcxy fcxyVar) {
        eaij eaijVar;
        if (fcxyVar instanceof eaij) {
            eaijVar = (eaij) fcxyVar;
            int i = eaijVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                eaijVar.c = i - Integer.MIN_VALUE;
            } else {
                eaijVar = new eaij(this, fcxyVar);
            }
        }
        eaij eaijVar2 = eaijVar;
        Object objB = eaijVar2.a;
        fcyl fcylVar = fcyl.a;
        int i2 = eaijVar2.c;
        if (i2 == 0) {
            fctl.b(objB);
            fbnd fbndVar = this.a;
            fbrk fbrkVarA = eaih.a;
            if (fbrkVarA == null) {
                synchronized (eaih.class) {
                    fbrkVarA = eaih.a;
                    if (fbrkVarA == null) {
                        fbrh fbrhVarA = fbrk.a();
                        fbrhVarA.c = fbrj.UNARY;
                        fbrhVarA.d = fbrk.c("com.google.android.libraries.photos.share.apiservice.proto.PhotosMediaShareService", "GetPhotosAccountState");
                        fbrhVarA.b();
                        eaha eahaVar2 = eaha.a;
                        evrr evrrVar = fcrj.a;
                        fbrhVarA.a = new fcrh(eahaVar2);
                        fbrhVarA.b = new fcrh(eahd.a);
                        fbrkVarA = fbrhVarA.a();
                        eaih.a = fbrkVarA;
                    }
                }
            }
            fbnc fbncVar = this.b;
            eaijVar2.c = 1;
            objB = fcnh.b(fbndVar, fbrkVarA, eahaVar, fbncVar, fbrgVar, eaijVar2);
            if (objB == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objB);
        }
        objB.getClass();
        return objB;
    }
}
