package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class ctlq implements fdpl {
    final /* synthetic */ fdpl a;
    final /* synthetic */ oxm b;
    final /* synthetic */ djqn c;
    final /* synthetic */ List d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ctlq(fdpl fdplVar, oxm oxmVar, djqn djqnVar, List list) {
        this.a = fdplVar;
        this.b = oxmVar;
        this.c = djqnVar;
        this.d = list;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdpl
    public final Object a(fdpm fdpmVar, fcxy fcxyVar) {
        Object objA = this.a.a(new ctlp(fdpmVar, this.b, this.c, this.d), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }
}
