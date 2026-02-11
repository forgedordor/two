package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class chka extends fcyz implements fdat {
    int a;
    final /* synthetic */ chkj b;
    Object c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public chka(fcxy fcxyVar, chkj chkjVar) {
        super(2, fcxyVar);
        this.b = chkjVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((chka) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00dc  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        elhq elhqVarA;
        Object obj2;
        chnc chncVarB;
        int iOrdinal;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        int i2 = 4;
        if (i == 0) {
            fctl.b(obj);
            chkj chkjVar = this.b;
            this.a = 1;
            obj = chkjVar.d(this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            obj2 = this.c;
            elhqVarA = (elhq) this.d;
            fctl.b(obj);
            chncVarB = chnc.b(((chmw) obj).c);
            if (chncVarB == null) {
                chncVarB = chnc.SHARE_TO_UNKNOWN;
            }
            chncVarB.getClass();
            iOrdinal = chncVarB.ordinal();
            if (iOrdinal != 0) {
                i2 = 1;
            } else if (iOrdinal == 1) {
                i2 = 2;
            } else if (iOrdinal == 2) {
                i2 = 3;
            } else if (iOrdinal != 3) {
                throw new fctg();
            }
            elqw elqwVar = ((elhq) obj2).a;
            elqwVar.copyOnWrite();
            elqz elqzVar = (elqz) elqwVar.instance;
            elqz elqzVar2 = elqz.a;
            elqzVar.g = i2 - 1;
            elqzVar.b |= 16;
            return elhqVarA.a();
        }
        fctl.b(obj);
        aofd aofdVar = (aofd) obj;
        if (aofdVar == null) {
            elhq elhqVarA2 = elhp.a((elqw) elqz.a.createBuilder());
            elhqVarA2.b(2);
            return elhqVarA2.a();
        }
        elhqVarA = elhp.a((elqw) elqz.a.createBuilder());
        elhqVarA.b(true != aofdVar.g() ? 2 : 3);
        boolean z = false;
        if (aofdVar.c().isPresent() && !aofdVar.f()) {
            z = true;
        }
        elqw elqwVar2 = elhqVarA.a;
        elqwVar2.copyOnWrite();
        elqz elqzVar3 = (elqz) elqwVar2.instance;
        elqzVar3.b |= 2;
        elqzVar3.d = z;
        boolean zD = aofdVar.d();
        elqwVar2.copyOnWrite();
        elqz elqzVar4 = (elqz) elqwVar2.instance;
        elqzVar4.b |= 4;
        elqzVar4.e = zD;
        elqwVar2.copyOnWrite();
        elqz elqzVar5 = (elqz) elqwVar2.instance;
        elqzVar5.b |= 8;
        elqzVar5.f = 4;
        chna chnaVar = (chna) this.b.a.b();
        this.d = elhqVarA;
        this.c = elhqVarA;
        this.a = 2;
        obj = chnaVar.a(this);
        if (obj != fcylVar) {
            obj2 = elhqVarA;
            chncVarB = chnc.b(((chmw) obj).c);
            if (chncVarB == null) {
            }
            chncVarB.getClass();
            iOrdinal = chncVarB.ordinal();
            if (iOrdinal != 0) {
            }
            elqw elqwVar3 = ((elhq) obj2).a;
            elqwVar3.copyOnWrite();
            elqz elqzVar6 = (elqz) elqwVar3.instance;
            elqz elqzVar22 = elqz.a;
            elqzVar6.g = i2 - 1;
            elqzVar6.b |= 16;
            return elhqVarA.a();
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        chka chkaVar = new chka(fcxyVar, this.b);
        chkaVar.d = obj;
        return chkaVar;
    }
}
