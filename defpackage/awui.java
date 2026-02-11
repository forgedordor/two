package defpackage;

import j$.util.function.Consumer$CC;
import java.util.ArrayList;
import java.util.Set;
import java.util.function.Consumer;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class awui extends fcyz implements fdat {
    int a;
    final /* synthetic */ awuo b;
    final /* synthetic */ Set c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public awui(awuo awuoVar, Set set, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = awuoVar;
        this.c = set;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((awui) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a8, code lost:
    
        if (r1.b(r3, r10) == r0) goto L27;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i != 0) {
            if (i == 1) {
            }
            awuo awuoVar = this.b;
            awuoVar.c.d(new Consumer() { // from class: awug
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void z(Object obj2) {
                    ((awvl) obj2).p();
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
            return fctx.a;
        }
        awuo awuoVar2 = this.b;
        this.a = 1;
        obj = awuoVar2.f(this);
        if (obj != fcylVar) {
        }
        return fcylVar;
        Set set = this.c;
        Iterable iterable = (Iterable) obj;
        ArrayList<awxn> arrayList = new ArrayList();
        for (Object obj2 : iterable) {
            if (set.contains(((awxn) obj2).b())) {
                arrayList.add(obj2);
            }
        }
        awuo awuoVar3 = this.b;
        if (((eoth) ((aros) awuoVar3.f).a.b()).a("bugle.log_active_token_not_canonical")) {
            for (awxn awxnVar : arrayList) {
                if (awxnVar.e().isPresent()) {
                    ekrw ekrwVarJ = awuo.a.j();
                    ekrwVarJ.X(eksq.a, "BugleCME");
                    ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/core/myidentity/BaseMyIdentityManager$updateActiveMyIdentities$1", "invokeSuspend", 124, "BaseMyIdentityManager.kt")).D("ActiveToken has canonicalToken set. ActiveToken: %s, canonicalToken: %s", awxnVar.b(), awxnVar.e());
                }
            }
        }
        awlc awlcVar = awuoVar3.c;
        awuh awuhVar = new awuh(iterable, arrayList, null);
        this.a = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new awui(this.b, this.c, fcxyVar);
    }
}
