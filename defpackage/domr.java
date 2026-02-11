package defpackage;

import android.content.Context;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import j$.time.Duration;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class domr implements domi {
    public final Context a;
    public final dndk b;
    private final domb c;
    private final domd d;
    private final domu e;
    private final fdjx f;
    private final fctc g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public domr(Context context, dndk dndkVar, domb dombVar, domd domdVar, domu domuVar, fdjx fdjxVar, final fcsu fcsuVar) {
        context.getClass();
        dndkVar.getClass();
        fdjxVar.getClass();
        fcsuVar.getClass();
        this.a = context;
        this.b = dndkVar;
        this.c = dombVar;
        this.d = domdVar;
        this.e = domuVar;
        this.f = fdjxVar;
        this.g = fctd.a(new fdae() { // from class: domj
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                Object objB = fcsuVar.b();
                objB.getClass();
                Optional optional = (Optional) objB;
                return (dluu) (optional.isPresent() ? optional.get() : new dluu(null));
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.domi
    public final /* synthetic */ Object a(domg domgVar, Uri uri, fcxy fcxyVar) {
        if (!dngm.b(domgVar.b) || domgVar.c.compareTo(Duration.ZERO) <= 0) {
            domgVar = null;
        }
        return domgVar == null ? d(uri, fcxyVar) : domgVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.domi
    public final Object b(final Uri uri, fcxy fcxyVar) {
        return this.c.b(new fdap() { // from class: domk
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) throws SecurityException, IllegalArgumentException {
                MediaMetadataRetriever mediaMetadataRetriever = (MediaMetadataRetriever) obj;
                mediaMetadataRetriever.getClass();
                mediaMetadataRetriever.setDataSource(this.a.a, uri);
                return fctx.a;
            }
        }, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.domi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Uri uri, fcxy fcxyVar) throws Throwable {
        domm dommVar;
        Object obj;
        if (fcxyVar instanceof domm) {
            dommVar = (domm) fcxyVar;
            int i = dommVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dommVar.d = i - Integer.MIN_VALUE;
            } else {
                dommVar = new domm(this, fcxyVar);
            }
        }
        Object objA = dommVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = dommVar.d;
        if (i2 == 0) {
            fctl.b(objA);
            if (e().a) {
                domd domdVar = this.d;
                domn domnVar = new domn(this, uri, null);
                dommVar.d = 1;
                Object objA2 = domdVar.a(domnVar, dommVar);
                if (objA2 != fcylVar) {
                    return objA2;
                }
            } else {
                dommVar.a = uri;
                dommVar.d = 2;
                objA = fdin.a(this.f.hE(), new domq(uri, this, null), dommVar);
                obj = uri;
                if (objA != fcylVar) {
                }
            }
            return fcylVar;
        }
        if (i2 == 1) {
            fctl.b(objA);
            return objA;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                fctl.b(objA);
                return objA;
            }
            if (i2 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
            return objA;
        }
        Object obj2 = dommVar.a;
        fctl.b(objA);
        obj = obj2;
        if (((Boolean) objA).booleanValue()) {
            dommVar.a = null;
            dommVar.d = 3;
            Object objA3 = this.d.a(new domp(this, (Uri) obj, null), dommVar);
            if (objA3 != fcylVar) {
                return objA3;
            }
        } else {
            domd domdVar2 = this.d;
            domo domoVar = new domo(this, (Uri) obj, null);
            dommVar.a = null;
            dommVar.d = 4;
            Object objA4 = domdVar2.a(domoVar, dommVar);
            if (objA4 != fcylVar) {
                return objA4;
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.domi
    public final Object d(final Uri uri, fcxy fcxyVar) {
        return this.e.b(new fdap() { // from class: doml
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) throws SecurityException, IllegalArgumentException {
                MediaMetadataRetriever mediaMetadataRetriever = (MediaMetadataRetriever) obj;
                mediaMetadataRetriever.getClass();
                mediaMetadataRetriever.setDataSource(this.a.a, uri);
                return fctx.a;
            }
        }, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final dluu e() {
        return (dluu) this.g.a();
    }
}
