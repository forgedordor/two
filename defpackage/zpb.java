package defpackage;

import androidx.car.app.model.Alert;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class zpb extends fcyz implements fdat {
    int a;
    final /* synthetic */ zpe b;
    private /* synthetic */ Object c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zpb(zpe zpeVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = zpeVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((zpb) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0060, code lost:
    
        if (r9 != r0) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c1  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fdjx fdjxVar;
        fdjx fdjxVar2;
        zpe zpeVar;
        fdjx fdjxVar3;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            fdjxVar = (fdjx) this.c;
            zpe zpeVar2 = this.b;
            if (zpeVar2.b.a()) {
                this.c = fdjxVar;
                this.a = 1;
                Object objD = zpeVar2.d("file_id_map", this);
                if (objD != fcylVar) {
                    fdjxVar2 = fdjxVar;
                    obj = objD;
                }
            } else {
                zpeVar = this.b;
                this.c = fdjxVar;
                this.a = 3;
                if (zpeVar.e(this) != fcylVar) {
                }
            }
            return fcylVar;
        }
        if (i != 1) {
            if (i != 2) {
                fdjxVar3 = (fdjx) this.c;
                fctl.b(obj);
                fdjy.e(fdjxVar3, null);
                return fctx.a;
            }
            fdjxVar2 = (fdjx) this.c;
            fctl.b(obj);
            Map map = (Map) obj;
            if (!map.isEmpty()) {
                zpe zpeVar3 = this.b;
                LinkedHashMap linkedHashMap = new LinkedHashMap(fcwa.a(map.size()));
                for (Map.Entry entry : map.entrySet()) {
                    Object key = entry.getKey();
                    Integer numG = fdgn.g((String) entry.getValue());
                    linkedHashMap.put(key, new Integer(numG != null ? numG.intValue() : Alert.DURATION_SHOW_INDEFINITELY));
                }
                zpeVar3.d.f(linkedHashMap);
            }
            fdjxVar = fdjxVar2;
            zpeVar = this.b;
            this.c = fdjxVar;
            this.a = 3;
            if (zpeVar.e(this) != fcylVar) {
                fdjxVar3 = fdjxVar;
                fdjy.e(fdjxVar3, null);
                return fctx.a;
            }
            return fcylVar;
        }
        fdjxVar2 = (fdjx) this.c;
        fctl.b(obj);
        Map map2 = (Map) obj;
        if (!map2.isEmpty()) {
            this.b.c.f(map2);
        }
        zpe zpeVar4 = this.b;
        this.c = fdjxVar2;
        this.a = 2;
        obj = zpeVar4.d("priority_map", this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        zpb zpbVar = new zpb(this.b, fcxyVar);
        zpbVar.c = obj;
        return zpbVar;
    }
}
