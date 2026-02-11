package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dnsh extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ dnsi c;
    final /* synthetic */ dnsj d;
    final /* synthetic */ String e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dnsh(dnsi dnsiVar, dnsj dnsjVar, String str, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = dnsiVar;
        this.d = dnsjVar;
        this.e = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dnsh) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v3, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006e  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fdlr fdlrVar;
        fdat fdatVar;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            dnsi dnsiVar = this.c;
            fdlr fdlrVar2 = dnsiVar.a.g;
            if (fdlrVar2 == null) {
                ekrd ekrdVar = (ekrd) dnsj.a.i();
                ekrdVar.Z(eksk.MEDIUM);
                ((ekrd) ekrdVar.h("com/google/android/libraries/compose/emoji/ui/screen/search/EmojiSearchRenderer$resultsRenderer$1", "checkInitJobBeforeSearch", 92, "EmojiSearchRenderer.kt")).q("`search` called before enabled.");
            } else {
                if (fdlrVar2.x()) {
                    ekrd ekrdVar2 = (ekrd) dnsj.a.i();
                    ekrdVar2.Z(eksk.MEDIUM);
                    ((ekrd) ekrdVar2.h("com/google/android/libraries/compose/emoji/ui/screen/search/EmojiSearchRenderer$resultsRenderer$1", "checkInitJobBeforeSearch", 95, "EmojiSearchRenderer.kt")).q("`enable` job was canceled.");
                }
                fdlrVar = this.d.g;
                if (fdlrVar != null) {
                    this.b = 1;
                    if (fdlrVar.o(this) != fcylVar) {
                    }
                    return fcylVar;
                }
            }
            this.d.g = null;
            dnsiVar.b();
            fdlrVar = this.d.g;
            if (fdlrVar != null) {
            }
        } else {
            if (i != 1) {
                Object obj2 = this.a;
                fctl.b(obj);
                fdatVar = obj2;
                fdatVar.a(obj, this.e);
                return fctx.a;
            }
            fctl.b(obj);
        }
        dnsj dnsjVar = this.d;
        String str = this.e;
        dnsjVar.i = str;
        fdat fdatVar2 = dnsjVar.e;
        this.a = fdatVar2;
        this.b = 2;
        obj = dnsjVar.d.b(str, this);
        if (obj != fcylVar) {
            fdatVar = fdatVar2;
            fdatVar.a(obj, this.e);
            return fctx.a;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new dnsh(this.c, this.d, this.e, fcxyVar);
    }
}
