package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class fp implements fm {
    final /* synthetic */ fr a;
    private final String b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fp(fr frVar, String str) {
        this.a = frVar;
        this.b = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0121, code lost:
    
        r3.add(r6);
     */
    @Override // defpackage.fm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h(ArrayList arrayList, ArrayList arrayList2) {
        fr frVar = this.a;
        ck ckVar = (ck) frVar.j.remove(this.b);
        boolean z = false;
        if (ckVar == null) {
            return false;
        }
        HashMap map = new HashMap();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            cg cgVar = (cg) arrayList.get(i);
            if (cgVar.d) {
                ArrayList arrayList3 = cgVar.e;
                int size2 = arrayList3.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    ea eaVar = ((gf) arrayList3.get(i2)).b;
                    if (eaVar != null) {
                        map.put(eaVar.l, eaVar);
                    }
                }
            }
        }
        List<String> list = ckVar.a;
        HashMap map2 = new HashMap(list.size());
        for (String str : list) {
            ea eaVar2 = (ea) map.get(str);
            if (eaVar2 != null) {
                map2.put(eaVar2.l, eaVar2);
            } else {
                Bundle bundleA = frVar.b.a(str, null);
                if (bundleA != null) {
                    ClassLoader classLoader = frVar.o.c.getClassLoader();
                    ea eaVarA = ((ga) bundleA.getParcelable("state")).a(frVar.k());
                    eaVarA.h = bundleA;
                    if (eaVarA.h.getBundle("savedInstanceState") == null) {
                        eaVarA.h.putBundle("savedInstanceState", new Bundle());
                    }
                    Bundle bundle = bundleA.getBundle("arguments");
                    if (bundle != null) {
                        bundle.setClassLoader(classLoader);
                    }
                    eaVarA.at(bundle);
                    map2.put(eaVarA.l, eaVarA);
                }
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (ci ciVar : ckVar.b) {
            cg cgVar2 = new cg(frVar);
            ciVar.a(cgVar2);
            int i3 = 0;
            while (true) {
                ArrayList arrayList5 = ciVar.b;
                if (i3 < arrayList5.size()) {
                    String str2 = (String) arrayList5.get(i3);
                    if (str2 != null) {
                        ea eaVar3 = (ea) map2.get(str2);
                        if (eaVar3 == null) {
                            throw new IllegalStateException("Restoring FragmentTransaction " + ciVar.f + " failed due to missing saved state for Fragment (" + str2 + ")");
                        }
                        ((gf) cgVar2.e.get(i3)).b = eaVar3;
                    }
                    i3++;
                }
            }
        }
        Iterator it = arrayList4.iterator();
        while (it.hasNext()) {
            ((cg) it.next()).h(arrayList, arrayList2);
            z = true;
        }
        return z;
    }
}
