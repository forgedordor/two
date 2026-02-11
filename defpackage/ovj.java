package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
final class ovj extends fcyz implements fdat {
    int a;
    final /* synthetic */ osg b;
    final /* synthetic */ ovn c;
    final /* synthetic */ oux d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ovj(osg osgVar, ovn ovnVar, oux ouxVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = osgVar;
        this.c = ovnVar;
        this.d = ouxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ovj) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0057, code lost:
    
        if (r1.g(r1, r2, r3, true, r6, r0.c, r10) == r8) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0083, code lost:
    
        if (r0.a(r2, r10) == r8) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x014f, code lost:
    
        if (r0.a(r1, r10) == r8) goto L79;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x013e  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        boolean z = true;
        if (i == 0) {
            fctl.b(obj);
            osg osgVar = this.b;
            if (osgVar instanceof osf) {
                oxd oxdVar = oxd.a;
                throw null;
            }
            if (osgVar instanceof osd) {
                osd osdVar = (osd) osgVar;
                if (osdVar.b == orr.a) {
                    ovn ovnVar = this.c;
                    List list = osdVar.c;
                    int i2 = osdVar.d;
                    int i3 = osdVar.e;
                    orq orqVar = osdVar.f;
                    orq orqVar2 = osdVar.g;
                    oux ouxVar = this.d;
                    this.a = 2;
                } else if (((Boolean) this.c.i.c()).booleanValue()) {
                    this.a = 3;
                    if (fdnh.a(this) != fcylVar) {
                        ovn ovnVar2 = this.c;
                        ovg ovgVarG = ovnVar2.d.g(this.b);
                        this.a = 4;
                    }
                }
                return fcylVar;
            }
            if (osgVar instanceof osb) {
                if (((Boolean) this.c.i.c()).booleanValue()) {
                    this.a = 5;
                    if (fdnh.a(this) != fcylVar) {
                    }
                    return fcylVar;
                }
            } else if (osgVar instanceof ose) {
                ovn ovnVar3 = this.c;
                ose oseVar = (ose) osgVar;
                orq orqVar3 = oseVar.a;
                orq orqVar4 = oseVar.b;
                ovnVar3.e.c(orqVar3);
            }
        } else if (i == 1 || i == 2) {
            fctl.b(obj);
        } else if (i != 3) {
            fctl.b(obj);
            if (i != 4) {
                if (i == 5) {
                    ovn ovnVar4 = this.c;
                    ovg ovgVarG2 = ovnVar4.d.g(this.b);
                    this.a = 6;
                }
                ovn ovnVar5 = this.c;
                final orr orrVar = ((osb) this.b).a;
                final oro oroVar = oro.b;
                ovnVar5.e.a(new fdap() { // from class: orw
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj2) {
                        orq orqVarA;
                        opc opcVar = (opc) obj2;
                        orq orqVar5 = opcVar != null ? opcVar.d : orq.a;
                        orp orpVar = oroVar;
                        int iOrdinal = orrVar.ordinal();
                        if (iOrdinal == 0) {
                            orqVarA = orq.a(orqVar5, orpVar, null, null, 6);
                        } else if (iOrdinal == 1) {
                            orqVarA = orq.a(orqVar5, null, orpVar, null, 5);
                        } else {
                            if (iOrdinal != 2) {
                                throw new fctg();
                            }
                            orqVarA = orq.a(orqVar5, null, null, orpVar, 3);
                        }
                        return ory.b(opcVar, orqVarA);
                    }
                });
                ovnVar5.g = false;
            }
            ovn ovnVar6 = this.c;
            osd osdVar2 = (osd) this.b;
            orq orqVar5 = osdVar2.f;
            orq orqVar6 = osdVar2.g;
            ory oryVar = ovnVar6.e;
            oryVar.c(orqVar5);
            opc opcVar = (opc) oryVar.c.c();
            orq orqVar7 = opcVar != null ? opcVar.d : null;
            if (orqVar7 == null) {
                throw new IllegalStateException("PagingDataPresenter.combinedLoadStatesCollection.stateFlow should not hold null CombinedLoadStates after Insert event.");
            }
            orr orrVar2 = osdVar2.b;
            boolean z2 = ((orrVar2 == orr.b && orqVar7.c.c) || (orrVar2 == orr.c && orqVar7.d.c)) ? false : true;
            List list2 = osdVar2.c;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it = list2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (!((oxd) it.next()).c.isEmpty()) {
                        z = false;
                        break;
                    }
                }
            }
            if (!z2) {
                ovnVar6.g = false;
            } else if (ovnVar6.g) {
                if (!z && ovnVar6.h >= ovnVar6.d.d) {
                    int i4 = ovnVar6.h;
                    ouc oucVar = ovnVar6.d;
                    if (i4 <= oucVar.d + oucVar.c) {
                        ovnVar6.g = false;
                    }
                }
            } else if (z) {
                osi osiVar = ovnVar6.l;
                if (osiVar != null) {
                    osiVar.a(ovnVar6.d.h(ovnVar6.h));
                }
            }
        } else {
            fctl.b(obj);
            ovn ovnVar22 = this.c;
            ovg ovgVarG3 = ovnVar22.d.g(this.b);
            this.a = 4;
        }
        osg osgVar2 = this.b;
        if ((osgVar2 instanceof osd) || (osgVar2 instanceof osb) || (osgVar2 instanceof osf)) {
            Iterator<T> it2 = this.c.f.iterator();
            while (it2.hasNext()) {
                ((fdae) it2.next()).invoke();
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new ovj(this.b, this.c, this.d, fcxyVar);
    }
}
