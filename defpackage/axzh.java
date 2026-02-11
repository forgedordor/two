package defpackage;

import com.google.android.apps.messaging.shared.datamodel.action.RebuildShortcutsAction;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class axzh implements eora {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eora
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        ((eksl) ((eksl) RebuildShortcutsAction.a.h()).h("com/google/android/apps/messaging/shared/datamodel/action/RebuildShortcutsAction$1", "onSuccess", 125, "RebuildShortcutsAction.java")).q("Successfully finished rebuilding shortcuts");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eora
    public final void hi(Throwable th) {
        ((eksl) ((eksl) ((eksl) RebuildShortcutsAction.a.j()).g(th)).h("com/google/android/apps/messaging/shared/datamodel/action/RebuildShortcutsAction$1", "onFailure", (char) 130, "RebuildShortcutsAction.java")).q("Error rebuilding shortcuts");
    }
}
