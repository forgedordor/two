package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class wjk extends fcyz implements fdau {
    int a;
    /* synthetic */ Object b;
    final /* synthetic */ wjy c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wjk(fcxy fcxyVar, wjy wjyVar) {
        super(3, fcxyVar);
        this.c = wjyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdau
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3) {
        wjk wjkVar = new wjk((fcxy) obj3, this.c);
        wjkVar.d = (fdpm) obj;
        wjkVar.b = obj2;
        return wjkVar.b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007f  */
    /* JADX WARN: Type inference failed for: r10v2, types: [fdpm, java.lang.Object] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fdpl wjtVar;
        fdpl fdplVarA;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i == 0) {
            ?? r10 = this.d;
            List<vvs> list = (List) this.b;
            if (list.isEmpty()) {
                wjtVar = new fdpu(wjy.b);
            } else {
                ArrayList arrayList = new ArrayList(fcva.p(list, 10));
                for (final vvs vvsVar : list) {
                    final wjy wjyVar = this.c;
                    dlti dltiVar = vvsVar instanceof vvr ? ((vvr) vvsVar).a : vvsVar instanceof vvn ? ((vvn) vvsVar).b : null;
                    if (dltiVar instanceof dlto) {
                        dlto dltoVar = (dlto) dltiVar;
                        if (le.y(dltoVar.a.a())) {
                            wkt wktVar = wjyVar.g;
                            String str = dltoVar.b;
                            fdae fdaeVar = new fdae() { // from class: wji
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdae
                                public final Object invoke() {
                                    ekrw ekrwVarG = wjy.a.g();
                                    ekrwVarG.X(eksq.a, "BugleComposeRow2");
                                    ekrd ekrdVar = (ekrd) ekrwVarG.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/DraftAttachmentUiAdapterImpl", "getUiDataFlow$lambda$4", 121, "DraftAttachmentUiAdapterImpl.kt");
                                    vvs vvsVar2 = vvsVar;
                                    ekrdVar.t("Putting in vCardFlowCache for %s", vvsVar2);
                                    return wjyVar.e.a(vvsVar2);
                                }
                            };
                            Map map = wktVar.a;
                            Object objInvoke = map.get(str);
                            if (objInvoke == null) {
                                objInvoke = fdaeVar.invoke();
                                map.put(str, objInvoke);
                            }
                            fdplVarA = (fdpl) objInvoke;
                        } else {
                            fdplVarA = wjyVar.e.a(vvsVar);
                        }
                    }
                    arrayList.add(fdplVarA);
                }
                wjtVar = new wjt((fdpl[]) fcva.ao(arrayList).toArray(new fdpl[0]), this.c, list);
            }
            this.a = 1;
            if (fdpy.c(r10, wjtVar, this) == fcylVar) {
                return fcylVar;
            }
        }
        return fctx.a;
    }
}
