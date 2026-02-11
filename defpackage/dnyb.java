package defpackage;

import android.content.ContentResolver;
import android.net.Uri;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.util.function.Consumer;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dnyb extends fcyz implements fdat {
    int a;
    int b;
    final /* synthetic */ dnvg c;
    final /* synthetic */ dnyn d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dnyb(dnvg dnvgVar, dnyn dnynVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = dnvgVar;
        this.d = dnynVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dnyb) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:18:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00b2  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        int i;
        Optional optional;
        fcyl fcylVar = fcyl.a;
        int i2 = this.b;
        Optional optional2 = null;
        if (i2 == 0) {
            fctl.b(obj);
            ekrd ekrdVar = (ekrd) dnyn.a.h().h("com/google/android/libraries/compose/emotify/ui/screen/EmotifyScreen$onStickerLongClicked$1$1", "invokeSuspend", 248, "EmotifyScreen.kt");
            String str = this.c.a;
            ekrdVar.t("Deleting custom sticker %s", str);
            dnvi dnviVarB = this.d.b();
            this.b = 1;
            if (dnviVarB.c(str, this) != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            i = this.a;
            fctl.b(obj);
            if (i != 0) {
                ((ekrd) dnyn.a.i().h("com/google/android/libraries/compose/emotify/ui/screen/EmotifyScreen$onStickerLongClicked$1$1", "invokeSuspend", 253, "EmotifyScreen.kt")).q("Failed to delete custom sticker");
            } else if (i > 1) {
                ((ekrd) dnyn.a.i().h("com/google/android/libraries/compose/emotify/ui/screen/EmotifyScreen$onStickerLongClicked$1$1", "invokeSuspend", 257, "EmotifyScreen.kt")).r("Deleted more than one matching custom sticker (%d)", i);
            }
            optional = this.d.ak;
            if (optional != null) {
                fdbq.c("emotifyEventLogger");
            } else {
                optional2 = optional;
            }
            final fdap fdapVar = new fdap() { // from class: dnxz
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj2) {
                    ((dnwx) obj2).b(dnwy.c);
                    return fctx.a;
                }
            };
            optional2.ifPresent(new Consumer() { // from class: dnya
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void z(Object obj2) {
                    fdapVar.invoke(obj2);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
            return fctx.a;
        }
        fctl.b(obj);
        dnyn dnynVar = this.d;
        ContentResolver contentResolver = dnynVar.a().getContentResolver();
        dnvg dnvgVar = this.c;
        int iDelete = contentResolver.delete(Uri.parse(dnvgVar.b), null, null);
        dneq dneqVar = dnynVar.am;
        if (dneqVar == null) {
            fdbq.c("usageProcessor");
            dneqVar = null;
        }
        dnwt dnwtVar = new dnwt(dnvgVar.a);
        this.a = iDelete;
        this.b = 2;
        Object objB = dneqVar.c.b(dnwtVar, this);
        if (objB != fcylVar) {
            objB = fctx.a;
        }
        if (objB != fcylVar) {
            i = iDelete;
            if (i != 0) {
            }
            optional = this.d.ak;
            if (optional != null) {
            }
            final fdap fdapVar2 = new fdap() { // from class: dnxz
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj2) {
                    ((dnwx) obj2).b(dnwy.c);
                    return fctx.a;
                }
            };
            optional2.ifPresent(new Consumer() { // from class: dnya
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void z(Object obj2) {
                    fdapVar2.invoke(obj2);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
            return fctx.a;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new dnyb(this.c, this.d, fcxyVar);
    }
}
