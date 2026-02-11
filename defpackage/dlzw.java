package defpackage;

import j$.time.Instant;
import java.nio.ByteBuffer;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dlzw implements fdpm {
    final /* synthetic */ dmaf a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dlzw(dmaf dmafVar) {
        this.a = dmafVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002b  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ Object fO(Object obj, fcxy fcxyVar) {
        Object objF;
        dlyp dlypVar = (dlyp) obj;
        dlwv dlwvVar = this.a.i;
        if (dlwvVar == null) {
            fdbq.c("encoder");
            dlwvVar = null;
        }
        if (!dlwvVar.k() && (dlypVar instanceof dlyo)) {
            dlyo dlyoVar = (dlyo) dlypVar;
            Instant instant = dlyoVar.a;
            objF = dlwvVar.f((ByteBuffer) dlyoVar.b, fcxyVar);
            if (objF != fcyl.a) {
                objF = fctx.a;
            }
        }
        return objF == fcyl.a ? objF : fctx.a;
    }
}
