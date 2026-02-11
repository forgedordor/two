package defpackage;

import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ProfilesTable;
import j$.util.Optional;
import j$.util.function.Function$CC;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class aobg extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ aobn c;
    final /* synthetic */ anty d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aobg(aobn aobnVar, anty antyVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = aobnVar;
        this.d = antyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((aobg) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v15, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00f8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x010e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x00e2 -> B:22:0x00e5). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Iterator it;
        fcyl fcylVar = fcyl.a;
        if (this.b != 0) {
            Object obj2 = this.a;
            fctl.b(obj);
            Iterator it2 = obj2;
            Collection collectionValues = ((ekgp) obj).values();
            collectionValues.getClass();
            ekgb ekgbVarA = ekfv.a(collectionValues);
            if (!ekgbVarA.isEmpty()) {
                return false;
            }
            ((chrj) ((Optional) this.c.g.b()).get()).b(ekgbVarA, 2);
            it = it2;
            if (it.hasNext()) {
                return true;
            }
            List list = (List) it.next();
            anty antyVar = this.d;
            ArrayList arrayList = new ArrayList(fcva.p(list, 10));
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                arrayList.add(new anue(String.valueOf(((ProfilesTable.BindData) it3.next()).o())));
            }
            eiju eijuVarB = antyVar.f(ekfv.a(arrayList)).b();
            this.a = it;
            this.b = 1;
            obj = fdxs.c(eijuVarB, this);
            it2 = it;
            if (obj == fcylVar) {
                return fcylVar;
            }
            Collection collectionValues2 = ((ekgp) obj).values();
            collectionValues2.getClass();
            ekgb ekgbVarA2 = ekfv.a(collectionValues2);
            if (!ekgbVarA2.isEmpty()) {
            }
        } else {
            fctl.b(obj);
            aobn aobnVar = this.c;
            if (!((Optional) aobnVar.g.b()).isPresent()) {
                ekrw ekrwVarH = aobn.a.h();
                ekrwVarH.X(eksq.a, "BugleProfiles");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/api/messaging/recipient/sync/RecipientRepositoryProfileUpdateExtensionImpl$revokeProfilesFromIneligibleRecipientsFuture$1", "invokeSuspend", 205, "RecipientRepositoryProfileUpdateExtensionImpl.kt")).q("Missing profile action sender, not revoking profiles");
                return false;
            }
            ekrw ekrwVarH2 = aobn.a.h();
            ekrwVarH2.X(eksq.a, "BugleProfiles");
            ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/api/messaging/recipient/sync/RecipientRepositoryProfileUpdateExtensionImpl$revokeProfilesFromIneligibleRecipientsFuture$1", "invokeSuspend", 208, "RecipientRepositoryProfileUpdateExtensionImpl.kt")).q("Starting revoke profiles from ineligible recipients");
            bsun bsunVarA = ProfilesTable.a();
            bsunVarA.A("revokeProfilesFromIneligibleRecipients");
            bsunVarA.c(new Function() { // from class: aobf
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj3) {
                    return new bstk[]{((bstj) obj3).b};
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            bsunVarA.s();
            ekgb ekgbVarZ = bsunVarA.b().z();
            if (ekgbVarZ == null) {
                return false;
            }
            it = fcva.aa(ekgbVarZ, (int) ((Number) aobnVar.d.b()).longValue()).iterator();
            if (it.hasNext()) {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new aobg(this.c, this.d, fcxyVar);
    }
}
