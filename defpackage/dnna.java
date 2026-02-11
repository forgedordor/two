package defpackage;

import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dnna {
    private static final dnce c = new dnce(0);
    private static final ekrg d = ekrg.c("com/google/android/libraries/compose/emoji/data/gboard/FrecentEmojiProvider");
    public final drob a;
    public final dner b;
    private final fctc e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dnna(drob drobVar, dner dnerVar) {
        drobVar.getClass();
        this.a = drobVar;
        this.b = dnerVar;
        this.e = fctd.a(new fdae() { // from class: dnmy
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return this.a.b.a(new dnfv(31));
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final dneq a() {
        return (dneq) this.e.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(int i, fcxy fcxyVar) throws Throwable {
        dnmz dnmzVar;
        if (fcxyVar instanceof dnmz) {
            dnmzVar = (dnmz) fcxyVar;
            int i2 = dnmzVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dnmzVar.d = i2 - Integer.MIN_VALUE;
            } else {
                dnmzVar = new dnmz(this, fcxyVar);
            }
        }
        Object objA = dnmzVar.b;
        fcyl fcylVar = fcyl.a;
        int i3 = dnmzVar.d;
        if (i3 == 0) {
            fctl.b(objA);
            fdpl fdplVarB = a().b(c);
            dnmzVar.a = i;
            dnmzVar.d = 1;
            objA = fdtc.a(fdplVarB, dnmzVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = dnmzVar.a;
            fctl.b(objA);
        }
        fdev fdevVar = (fdev) objA;
        ((ekrd) d.e().h("com/google/android/libraries/compose/emoji/data/gboard/FrecentEmojiProvider", "getFrecents", 34, "FrecentEmojiProvider.kt")).t("Has frecent emojis: %b", Boolean.valueOf(fdevVar.a().hasNext()));
        fdev fdevVarL = fdey.l(new fdek(fdey.j(fdevVar, new fdap() { // from class: dnmx
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                dnes dnesVar = (dnes) obj;
                dnesVar.getClass();
                String string = ((dnmj) dnesVar.a).a().a().toString();
                String strC = this.a.a.c(string);
                return strC == null ? string : strC;
            }
        })), i);
        int i4 = ekgb.d;
        ekfw ekfwVar = new ekfw();
        Iterator itA = fdevVarL.a();
        while (itA.hasNext()) {
            ekfwVar.h((String) itA.next());
        }
        ekgb ekgbVarG = ekfwVar.g();
        ekgbVarG.getClass();
        return ekgbVarG;
    }
}
