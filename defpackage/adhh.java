package defpackage;

import com.google.android.apps.messaging.conversation.draft.model.GalleryContent;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class adhh extends fcyz implements fdat {
    Object a;
    Object b;
    Object c;
    int d;
    int e;
    final /* synthetic */ adhk f;
    final /* synthetic */ GalleryContent g;
    final /* synthetic */ int h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public adhh(adhk adhkVar, GalleryContent galleryContent, int i, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.f = adhkVar;
        this.g = galleryContent;
        this.h = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((adhh) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0047, code lost:
    
        if (r9 != r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0066, code lost:
    
        if (r9 != r0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00a7, code lost:
    
        if (defpackage.dphg.a(r4, r5, new defpackage.dphd(), r8) != r0) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b7  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        dosh doshVar;
        Object obj2;
        int i;
        Object obj3;
        Object obj4;
        fcyl fcylVar = fcyl.a;
        int i2 = this.e;
        if (i2 == 0) {
            fctl.b(obj);
            adhk adhkVar = this.f;
            this.e = 1;
            obj = adhkVar.e.b(this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 == 1) {
            fctl.b(obj);
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    i = this.d;
                    obj3 = this.c;
                    obj2 = this.b;
                    Object obj5 = this.a;
                    fctl.b(obj);
                    obj4 = obj5;
                    if (obj4 != null) {
                        ea eaVar = (ea) obj3;
                        adhl.a(eaVar, (GalleryContent) obj2, (dosh) obj4, i);
                    }
                    return fctx.a;
                }
                fctl.b(obj);
                doshVar = (dosh) obj;
                dosh doshVar2 = doshVar;
                cczv cczvVar = cgwx.a;
                if (((Boolean) ((cczi) cgwx.g.get()).e()).booleanValue()) {
                    if (doshVar2 != null) {
                        adhk adhkVar2 = this.f;
                        adhl.a(adhkVar2.b, this.g, doshVar2, this.h);
                    }
                    return fctx.a;
                }
                adhk adhkVar3 = this.f;
                obj2 = this.g;
                int i3 = this.h;
                ea eaVar2 = adhkVar3.b;
                if (!eaVar2.aI()) {
                    lvc lvcVarP = eaVar2.P();
                    lvcVarP.getClass();
                    lva lvaVar = lva.ON_RESUME;
                    this.a = doshVar2;
                    this.b = obj2;
                    this.c = eaVar2;
                    this.d = i3;
                    this.e = 4;
                }
                i = i3;
                obj3 = eaVar2;
                obj4 = doshVar2;
                if (obj4 != null) {
                }
                return fctx.a;
            }
            fctl.b(obj);
            doshVar = (dosh) obj;
            dosh doshVar22 = doshVar;
            cczv cczvVar2 = cgwx.a;
            if (((Boolean) ((cczi) cgwx.g.get()).e()).booleanValue()) {
            }
        }
        dlsu dlsuVar = (dlsu) obj;
        if (dlsuVar == null) {
            adhk adhkVar4 = this.f;
            GalleryContent galleryContent = this.g;
            int i4 = this.h;
            this.e = 2;
            obj = adhkVar4.b(galleryContent, i4, this);
        } else {
            adhk adhkVar5 = this.f;
            adhf adhfVar = new adhf(adhkVar5);
            adhg adhgVar = new adhg(adhkVar5, this.g, this.h, null);
            this.e = 3;
            obj = adhkVar5.d.b(dlsuVar, adhfVar, adhgVar, this);
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new adhh(this.f, this.g, this.h, fcxyVar);
    }
}
