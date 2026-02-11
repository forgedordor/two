package defpackage;

import j$.time.Instant;
import j$.util.DesugarCollections;

/* compiled from: PG */
/* loaded from: classes8.dex */
final class cnea extends fcyz implements fdat {
    Object a;
    Object b;
    Object c;
    Object d;
    Object e;
    int f;
    final /* synthetic */ ezol g;
    final /* synthetic */ ezol h;
    final /* synthetic */ cnef i;
    final /* synthetic */ Instant j;
    final /* synthetic */ eqfu k;
    final /* synthetic */ Iterable l;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cnea(ezol ezolVar, ezol ezolVar2, cnef cnefVar, Instant instant, eqfu eqfuVar, Iterable iterable, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.g = ezolVar;
        this.h = ezolVar2;
        this.i = cnefVar;
        this.j = instant;
        this.k = eqfuVar;
        this.l = iterable;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cnea) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v7, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00fb, code lost:
    
        if (((defpackage.cnef) r8).i(r0, "handleOthersAddedToGroup", r10) != r6) goto L36;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        ezol ezolVar;
        Object objK;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object objA;
        fcyl fcylVar = fcyl.a;
        int i = this.f;
        if (i == 0) {
            fctl.b(obj);
            ezol ezolVar2 = this.g;
            int i2 = ezolVar2.b;
            felm felmVarB = felm.b(i2);
            if (felmVarB == null) {
                felmVarB = felm.UNRECOGNIZED;
            }
            felm felmVar = felm.GROUP_ID;
            if (felmVarB != felmVar) {
                felm felmVarB2 = felm.b(i2);
                if (felmVarB2 == null) {
                    felmVarB2 = felm.UNRECOGNIZED;
                }
                throw new IllegalStateException("Group ID expected to be of type GROUP_ID, but instead was type " + felmVarB2.a() + ".");
            }
            ezolVar = this.h;
            if (ezolVar != null) {
                felm felmVarB3 = felm.b(ezolVar.b);
                if (felmVarB3 == null) {
                    felmVarB3 = felm.UNRECOGNIZED;
                }
                if (felmVarB3 == felmVar) {
                    throw new IllegalStateException("Updater ID should not be of type GROUP_ID.");
                }
            }
            cnef cnefVar = this.i;
            Object obj6 = ezolVar2.c;
            obj6.getClass();
            Instant instant = this.j;
            eqfu eqfuVar = this.k;
            this.a = cnefVar;
            this.b = cnefVar;
            this.c = obj6;
            this.d = ezolVar;
            this.e = instant;
            this.f = 1;
            objK = cnefVar.k(eqfuVar);
            if (objK != fcylVar) {
                obj2 = cnefVar;
                obj3 = obj6;
                obj4 = instant;
                obj5 = obj2;
            }
            return fcylVar;
        }
        if (i == 1) {
            obj4 = this.e;
            Object obj7 = this.d;
            Object obj8 = this.c;
            Object obj9 = this.b;
            obj5 = this.a;
            fctl.b(obj);
            obj2 = obj9;
            obj3 = obj8;
            ezolVar = obj7;
            objK = obj;
        } else {
            if (i != 2) {
                fctl.b(obj);
                return fctx.a;
            }
            Object obj10 = this.a;
            fctl.b(obj);
            obj5 = obj10;
            objA = obj;
            Iterable iterable = this.l;
            aude audeVarA = audd.a((audb) ((audc) objA).toBuilder());
            audb audbVar = audeVarA.a;
            DesugarCollections.unmodifiableList(((audc) audbVar.instance).g).getClass();
            ekrg ekrgVar = cnef.a;
            audbVar.c(cnds.b(iterable));
            audc audcVarA = audeVarA.a();
            this.a = null;
            this.f = 3;
        }
        this.a = obj5;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = 2;
        ekrg ekrgVar2 = cnef.a;
        objA = ((cnef) obj2).a((String) obj3, ezolVar, (Instant) obj4, (audg) objK, this);
        if (objA != fcylVar) {
            Iterable iterable2 = this.l;
            aude audeVarA2 = audd.a((audb) ((audc) objA).toBuilder());
            audb audbVar2 = audeVarA2.a;
            DesugarCollections.unmodifiableList(((audc) audbVar2.instance).g).getClass();
            ekrg ekrgVar3 = cnef.a;
            audbVar2.c(cnds.b(iterable2));
            audc audcVarA2 = audeVarA2.a();
            this.a = null;
            this.f = 3;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new cnea(this.g, this.h, this.i, this.j, this.k, this.l, fcxyVar);
    }
}
