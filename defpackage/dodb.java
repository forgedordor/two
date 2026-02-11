package defpackage;

import java.io.IOException;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dodb extends fcyz implements fdat {
    Object a;
    Object b;
    int c;
    final /* synthetic */ dode d;
    final /* synthetic */ String e;
    private /* synthetic */ Object f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dodb(dode dodeVar, String str, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.d = dodeVar;
        this.e = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dodb) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r4v7, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009f  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fdkf fdkfVarC;
        fdkf fdkfVar;
        IOException e;
        fdat fdatVar;
        Object obj2;
        fdap fdapVar;
        fcyl fcylVar = fcyl.a;
        int i = this.c;
        try {
        } catch (IOException e2) {
            ((ekrd) ((ekrd) dode.a.i()).g(e2).h("com/google/android/libraries/compose/gifsticker/ui/screen/search/GifStickerSearchRenderer$resultsRenderer$1$search$1$1", "invokeSuspend", 104, "GifStickerSearchRenderer.kt")).q("Unable to fetch GIFs/stickers related searches.");
        }
        if (i == 0) {
            fctl.b(obj);
            fdjx fdjxVar = (fdjx) this.f;
            dode dodeVar = this.d;
            String str = this.e;
            fdkf fdkfVarC2 = fdil.c(fdjxVar, null, new doda(dodeVar, str, null), 3);
            boolean zF = dodeVar.d.f();
            Boolean boolValueOf = Boolean.valueOf(zF);
            boolValueOf.getClass();
            if (true != zF) {
                boolValueOf = null;
            }
            if (boolValueOf != null) {
                boolValueOf.booleanValue();
                fdkfVarC = fdil.c(fdjxVar, null, new docz(dodeVar, str, null), 3);
            } else {
                fdkfVarC = null;
            }
            try {
                fdat fdatVar2 = dodeVar.e;
                this.f = fdkfVarC;
                this.a = fdatVar2;
                this.b = str;
                this.c = 1;
                Object objC = fdkfVarC2.c(this);
                if (objC != fcylVar) {
                    fdkfVar = fdkfVarC;
                    obj = objC;
                    fdatVar = fdatVar2;
                    obj2 = str;
                }
            } catch (IOException e3) {
                fdkfVar = fdkfVarC;
                e = e3;
                ((ekrd) ((ekrd) dode.a.i()).g(e).h("com/google/android/libraries/compose/gifsticker/ui/screen/search/GifStickerSearchRenderer$resultsRenderer$1$search$1$1", "invokeSuspend", 93, "GifStickerSearchRenderer.kt")).q("Unable to fetch GIFs/stickers search results.");
                this.d.f.a(this.e, e);
                if (fdkfVar != null) {
                }
                return fctx.a;
            }
            return fcylVar;
        }
        if (i != 1) {
            fdapVar = (fdap) this.f;
            fctl.b(obj);
            fdapVar.invoke(obj);
            return fctx.a;
        }
        obj2 = this.b;
        Object obj3 = this.a;
        fdkfVar = (fdkf) this.f;
        try {
            fctl.b(obj);
            fdatVar = obj3;
        } catch (IOException e4) {
            e = e4;
            ((ekrd) ((ekrd) dode.a.i()).g(e).h("com/google/android/libraries/compose/gifsticker/ui/screen/search/GifStickerSearchRenderer$resultsRenderer$1$search$1$1", "invokeSuspend", 93, "GifStickerSearchRenderer.kt")).q("Unable to fetch GIFs/stickers search results.");
            this.d.f.a(this.e, e);
            if (fdkfVar != null) {
            }
            return fctx.a;
        }
        fdatVar.a(obj2, obj);
        if (fdkfVar != null) {
            fdap fdapVar2 = this.d.g;
            this.f = fdapVar2;
            this.a = null;
            this.b = null;
            this.c = 2;
            Object objC2 = fdkfVar.c(this);
            if (objC2 != fcylVar) {
                fdapVar = fdapVar2;
                obj = objC2;
                fdapVar.invoke(obj);
            }
            return fcylVar;
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        dodb dodbVar = new dodb(this.d, this.e, fcxyVar);
        dodbVar.f = obj;
        return dodbVar;
    }
}
