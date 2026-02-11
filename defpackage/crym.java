package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class crym extends fcyz implements fdat {
    int a;
    final /* synthetic */ cryo b;
    final /* synthetic */ ConversationIdType c;
    final /* synthetic */ csnx d;
    final /* synthetic */ cryl e;
    final /* synthetic */ eofr f;
    final /* synthetic */ eofg g;
    final /* synthetic */ int h;
    final /* synthetic */ int i;
    final /* synthetic */ int j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public crym(cryo cryoVar, ConversationIdType conversationIdType, csnx csnxVar, cryl crylVar, int i, eofr eofrVar, int i2, int i3, eofg eofgVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = cryoVar;
        this.c = conversationIdType;
        this.d = csnxVar;
        this.e = crylVar;
        this.h = i;
        this.f = eofrVar;
        this.i = i2;
        this.j = i3;
        this.g = eofgVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((crym) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0054, code lost:
    
        if (r0.d != false) goto L27;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        crym crymVar;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i != 0) {
            crymVar = this;
        } else {
            cryk crykVar = (cryk) this.b.a.b();
            ConversationIdType conversationIdType = this.c;
            csnx csnxVar = this.d;
            cryl crylVar = this.e;
            this.a = 1;
            crymVar = this;
            obj = crykVar.k(null, conversationIdType, csnxVar, crylVar, crymVar);
            if (obj == fcylVar) {
                return fcylVar;
            }
        }
        int i2 = crymVar.h;
        eofc eofcVar = (eofc) obj;
        if (i2 == 8) {
            eofr eofrVar = crymVar.f;
            if (eofrVar == eofr.BLOCKED) {
                eoew eoewVar = ((eofe) eofcVar.instance).l;
                if (eoewVar == null) {
                    eoewVar = eoew.a;
                }
                if (!eoewVar.d) {
                }
                return fctx.a;
            }
            if (eofrVar == eofr.UNBLOCKED) {
                eoew eoewVar2 = ((eofe) eofcVar.instance).l;
                if (eoewVar2 == null) {
                    eoewVar2 = eoew.a;
                }
            }
            i2 = 8;
        }
        eofn eofnVar = (eofn) eofs.a.createBuilder();
        eofr eofrVar2 = crymVar.f;
        eofnVar.copyOnWrite();
        eofs eofsVar = (eofs) eofnVar.instance;
        eofsVar.c = eofrVar2.a();
        eofsVar.b |= 1;
        int i3 = crymVar.i;
        eofnVar.copyOnWrite();
        eofs eofsVar2 = (eofs) eofnVar.instance;
        eofsVar2.d = eofq.a(i3);
        eofsVar2.b |= 2;
        if (i2 != 0) {
            eofnVar.copyOnWrite();
            eofs eofsVar3 = (eofs) eofnVar.instance;
            if (i2 == 1) {
                throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
            }
            eofsVar3.e = i2 - 2;
            eofsVar3.b |= 4;
        }
        int i4 = crymVar.j;
        if (i4 != 0) {
            eofnVar.copyOnWrite();
            eofs eofsVar4 = (eofs) eofnVar.instance;
            if (i4 == 1) {
                throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
            }
            eofsVar4.f = i4 - 2;
            eofsVar4.b |= 8;
        }
        eofg eofgVar = crymVar.g;
        if (eofgVar != null) {
            eofnVar.copyOnWrite();
            eofs eofsVar5 = (eofs) eofnVar.instance;
            eofsVar5.g = eofgVar.a();
            eofsVar5.b |= 16;
        }
        eofcVar.copyOnWrite();
        eofe eofeVar = (eofe) eofcVar.instance;
        eofs eofsVar6 = (eofs) eofnVar.build();
        eofe eofeVar2 = eofe.a;
        eofsVar6.getClass();
        eofeVar.d = eofsVar6;
        eofeVar.c = 6;
        cryb crybVar = (cryb) crymVar.b.b.b();
        eoea eoeaVar = (eoea) eoeb.a.createBuilder();
        eoeaVar.copyOnWrite();
        eoeb eoebVar = (eoeb) eoeaVar.instance;
        eofe eofeVar3 = (eofe) eofcVar.build();
        eofeVar3.getClass();
        eoebVar.c = eofeVar3;
        eoebVar.b = 1;
        evsn evsnVarBuild = eoeaVar.build();
        evsnVarBuild.getClass();
        crybVar.b((eoeb) evsnVarBuild);
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new crym(this.b, this.c, this.d, this.e, this.h, this.f, this.i, this.j, this.g, fcxyVar);
    }
}
