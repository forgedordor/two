package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class atkx extends fcyz implements fdat {
    final /* synthetic */ atkz a;
    final /* synthetic */ athh b;
    final /* synthetic */ eyfn c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public atkx(atkz atkzVar, athh athhVar, eyfn eyfnVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.a = atkzVar;
        this.b = athhVar;
        this.c = eyfnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((atkx) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    @Override // defpackage.fcyt
    public final Object b(Object obj) throws Throwable {
        fctl.b(obj);
        atkz atkzVar = this.a;
        athh athhVar = this.b;
        eyfn eyfnVar = this.c;
        eieu eieuVarH = eiiy.h("FileProcessingDatabaseOperations#updateFileTransferEntryWithThumbnailEncryptionMetadata");
        try {
            atkzVar.w(athhVar, eyfnVar, atmy.b);
            fczl.a(eieuVarH, null);
            return fctx.a;
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new atkx(this.a, this.b, this.c, fcxyVar);
    }
}
