package defpackage;

import android.net.Uri;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.util.Iterator;
import java.util.function.Consumer;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dnon implements dnnv {
    private final dngx a;
    private final Optional b;
    private final dtpd c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dnon(dngx dngxVar, Optional optional, Optional optional2) {
        optional.getClass();
        this.a = dngxVar;
        this.b = optional2;
        this.c = (dtpd) fdct.b(optional);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.dnnv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, fcxy fcxyVar) throws Throwable {
        dnom dnomVar;
        Object next;
        if (fcxyVar instanceof dnom) {
            dnomVar = (dnom) fcxyVar;
            int i = dnomVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dnomVar.c = i - Integer.MIN_VALUE;
            } else {
                dnomVar = new dnom(this, fcxyVar);
            }
        }
        Object objA = dnomVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dnomVar.c;
        final Uri uri = null;
        uri = null;
        if (i2 == 0) {
            fctl.b(objA);
            dtpd dtpdVar = this.c;
            if (dtpdVar != null) {
                Optional optional = this.b;
                final fdap fdapVar = new fdap() { // from class: dnoi
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj) {
                        uiz uizVar = (uiz) obj;
                        uizVar.getClass();
                        ((aipo) uizVar.b.b()).b("Bugle.Compose.Mdd.Download.EmojiSearch.Duration");
                        return fctx.a;
                    }
                };
                optional.ifPresent(new Consumer() { // from class: dnoj
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        fdapVar.invoke(obj);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                });
                dngx dngxVar = this.a;
                dnomVar.d = str;
                dnomVar.c = 1;
                objA = dngxVar.a(str, dtpdVar, dnomVar);
                if (objA == fcylVar) {
                    return fcylVar;
                }
            }
            return uri;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        str = dnomVar.d;
        fctl.b(objA);
        dtma dtmaVar = (dtma) objA;
        if (dtmaVar != null) {
            evtg evtgVar = dtmaVar.h;
            evtgVar.getClass();
            Iterator<E> it = evtgVar.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (fdbq.f(((dtlw) next).c, str)) {
                    break;
                }
            }
            dtlw dtlwVar = (dtlw) next;
            uri = Uri.parse(dtlwVar != null ? dtlwVar.d : null);
        }
        Optional optional2 = this.b;
        final fdap fdapVar2 = new fdap() { // from class: dnok
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                uiz uizVar = (uiz) obj;
                uizVar.getClass();
                ((aipo) uizVar.b.b()).k("Bugle.Compose.Mdd.Download.EmojiSearch.Duration");
                ((ains) uizVar.a.b()).e("Bugle.Compose.Mdd.Download.EmojiSearch.Count", uri == null ? 2 : 1);
                return fctx.a;
            }
        };
        optional2.ifPresent(new Consumer() { // from class: dnol
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                fdapVar2.invoke(obj);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
        return uri;
    }
}
