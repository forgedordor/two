package defpackage;

import java.util.logging.Level;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class aabd implements dnhq {
    final /* synthetic */ aabj a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aabd(aabj aabjVar) {
        this.a = aabjVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void a(dltd dltdVar) {
        if (dltdVar instanceof dnvg) {
            aaag aaagVar = this.a.p;
            if (aaagVar != null) {
                aaagVar.a((dnvg) dltdVar);
            } else {
                ekrd ekrdVarA = aabj.b.a(Level.WARNING);
                ekrdVarA.X(eksq.a, "BugleReactions");
                ((ekrd) ekrdVarA.h("com/google/android/apps/messaging/conversation2/screen/bottomsheets/reactionpicker/fragment/ReactionPickerFragmentPeer$customReactionHandlingAttachmentController$1", "handleAttachment", 213, "ReactionPickerFragmentPeer.kt")).q("Custom sticker selected before customStickerHandler was initialized");
            }
        } else if (dltdVar instanceof dojr) {
            fdap fdapVar = this.a.q;
            if (fdapVar != null) {
                fdapVar.invoke(((dojr) dltdVar).b);
            } else {
                ekrd ekrdVarA2 = aabj.b.a(Level.WARNING);
                ekrdVarA2.X(eksq.a, "BugleReactions");
                ((ekrd) ekrdVarA2.h("com/google/android/apps/messaging/conversation2/screen/bottomsheets/reactionpicker/fragment/ReactionPickerFragmentPeer$customReactionHandlingAttachmentController$1", "handleAttachment", 219, "ReactionPickerFragmentPeer.kt")).q("Image selected before onCameraGalleryMediaSelected was initialized");
            }
        }
        this.a.c.hh();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dnhq
    public final Object b(dltd dltdVar, dnhn dnhnVar, fcxy fcxyVar) {
        a(dltdVar);
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dnhq
    public final void e(dltd dltdVar) {
        dltdVar.getClass();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dnhq
    public final void f(dltd dltdVar) {
        a(dltdVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dnhq
    public final boolean h() {
        return true;
    }

    @Override // defpackage.dnhq
    public final void d() {
    }
}
