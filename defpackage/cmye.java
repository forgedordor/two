package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.suggestions.SuggestionData;
import java.util.Iterator;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cmye {
    private final Set a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cmye(Set set) {
        set.getClass();
        this.a = set;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:31:0x0085 */
    /* JADX DEBUG: Multi-variable search result rejected for r10v6, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r2v11, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r8v8, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0085, code lost:
    
        if (r2 == false) goto L32;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x005e -> B:30:0x0084). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0071 -> B:26:0x0075). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(SuggestionData suggestionData, cmxw cmxwVar, int i, fcxy fcxyVar) throws Throwable {
        cmyd cmydVar;
        SuggestionData suggestionData2;
        Iterator it;
        int i2;
        cmxw cmxwVar2;
        SuggestionData suggestionData3;
        int i3;
        boolean z;
        cmxw cmxwVar3;
        Iterator it2;
        cmxw cmxwVar4;
        Iterator it3;
        if (fcxyVar instanceof cmyd) {
            cmydVar = (cmyd) fcxyVar;
            int i4 = cmydVar.f;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                cmydVar.f = i4 - Integer.MIN_VALUE;
            } else {
                cmydVar = new cmyd(this, fcxyVar);
            }
        }
        Object obj = cmydVar.d;
        fcyl fcylVar = fcyl.a;
        int i5 = cmydVar.f;
        boolean z2 = false;
        if (i5 == 0) {
            fctl.b(obj);
            Set set = this.a;
            if (!set.isEmpty()) {
                suggestionData2 = suggestionData;
                it = set.iterator();
                i2 = i;
                cmxwVar2 = cmxwVar;
                if (it.hasNext()) {
                    cmyf cmyfVar = (cmyf) it.next();
                    it2 = it;
                    cmxwVar3 = cmxwVar2;
                    if (cmyfVar.a(suggestionData2)) {
                        cmydVar.a = suggestionData2;
                        cmydVar.b = cmxwVar2;
                        cmydVar.g = i2;
                        cmydVar.c = it;
                        cmydVar.f = 1;
                        Object objB = cmyfVar.b(suggestionData2, cmxwVar2, i2, cmydVar);
                        if (objB == fcylVar) {
                            return fcylVar;
                        }
                        suggestionData3 = suggestionData2;
                        i3 = i2;
                        obj = objB;
                        it3 = it;
                        cmxwVar4 = cmxwVar2;
                        if (((Boolean) obj).booleanValue()) {
                        }
                    }
                    z = true;
                    it = it2;
                    cmxwVar2 = cmxwVar3;
                }
            }
            z2 = true;
            return Boolean.valueOf(z2);
        }
        if (i5 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Object obj2 = cmydVar.c;
        i3 = cmydVar.g;
        Object obj3 = cmydVar.b;
        Object obj4 = cmydVar.a;
        fctl.b(obj);
        suggestionData3 = obj4;
        it3 = obj2;
        cmxwVar4 = obj3;
        if (((Boolean) obj).booleanValue()) {
            i2 = i3;
            suggestionData2 = suggestionData3;
            z = false;
            it = it3;
            cmxwVar2 = cmxwVar4;
        } else {
            i2 = i3;
            suggestionData2 = suggestionData3;
            it2 = it3;
            cmxwVar3 = cmxwVar4;
            z = true;
            it = it2;
            cmxwVar2 = cmxwVar3;
        }
    }
}
