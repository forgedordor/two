package defpackage;

import com.google.android.apps.messaging.conversation.draft.model.GalleryContent;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class adhk implements adhd {
    public final fdjx a;
    public final ea b;
    public final dose c;
    public final doqz d;
    public final addt e;
    private final addy f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public adhk(fdjx fdjxVar, ea eaVar, dose doseVar, doqz doqzVar, addt addtVar, addy addyVar) {
        fdjxVar.getClass();
        addtVar.getClass();
        this.a = fdjxVar;
        this.b = eaVar;
        this.c = doseVar;
        this.d = doqzVar;
        this.e = addtVar;
        this.f = addyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.adhd
    public final void a(GalleryContent galleryContent, int i) {
        galleryContent.getClass();
        auvw.k(lvk.a(this.b), null, null, new adhh(this, galleryContent, i, null), 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(GalleryContent galleryContent, int i, fcxy fcxyVar) {
        adhi adhiVar;
        Object obj;
        if (fcxyVar instanceof adhi) {
            adhiVar = (adhi) fcxyVar;
            int i2 = adhiVar.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                adhiVar.e = i2 - Integer.MIN_VALUE;
            } else {
                adhiVar = new adhi(this, fcxyVar);
            }
        }
        Object objB = adhiVar.c;
        fcyl fcylVar = fcyl.a;
        int i3 = adhiVar.e;
        if (i3 == 0) {
            fctl.b(objB);
            dose doseVar = this.c;
            dorb dorbVarA = adhe.a(galleryContent.b());
            adhiVar.a = galleryContent;
            adhiVar.b = i;
            adhiVar.e = 1;
            objB = doseVar.b(dorbVarA, adhiVar);
            obj = galleryContent;
            if (objB != fcylVar) {
            }
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objB);
            return objB;
        }
        i = adhiVar.b;
        Object obj2 = adhiVar.a;
        fctl.b(objB);
        obj = obj2;
        dosh doshVar = (dosh) objB;
        if (doshVar != null) {
            return doshVar;
        }
        adhiVar.a = null;
        adhiVar.e = 2;
        final fdiu fdiuVar = new fdiu(fcym.c(adhiVar), 1);
        fdiuVar.B();
        ea eaVar = this.b;
        if (eaVar.I().h("photos_sharing_option_tray") == null) {
            adgr adgrVar = new adgr();
            eyhj.e(adgrVar);
            GalleryContent galleryContent2 = (GalleryContent) obj;
            dorb dorbVarA2 = adhe.a(galleryContent2.b());
            dorbVarA2.getClass();
            ((dosd) adgrVar).an = dorbVarA2;
            dose doseVar2 = this.c;
            addy addyVar = this.f;
            String strB = galleryContent2.b();
            cczv cczvVar = cgwx.a;
            String str = (String) cgwx.e.e();
            ((dosd) adgrVar).ah = new dors(fdiuVar);
            ((dosd) adgrVar).ai = new fdae() { // from class: dorn
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdae
                public final Object invoke() {
                    fdis fdisVar = fdiuVar;
                    if (!fdisVar.k()) {
                        fdisVar.w(null);
                    }
                    return fctx.a;
                }
            };
            ((dosd) adgrVar).aj = doseVar2;
            ((dosd) adgrVar).ao = addyVar;
            ((dosd) adgrVar).al = strB;
            if (str != null) {
                ((dosd) adgrVar).ak = str;
            }
            if (((dosd) adgrVar).ag != null) {
                adgrVar.be();
            }
            ((dosd) adgrVar).am = true;
            adgrVar.t(eaVar.I(), "photos_sharing_option_tray");
            adgu adguVarH = adgrVar.H();
            adguVarH.a(galleryContent2);
            adguVarH.c = i;
        } else {
            fdiuVar.h(null);
        }
        Object objM = fdiuVar.m();
        return objM == fcylVar ? fcylVar : objM;
    }
}
