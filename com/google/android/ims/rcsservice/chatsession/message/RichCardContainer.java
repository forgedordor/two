package com.google.android.ims.rcsservice.chatsession.message;

import defpackage.cqaz;
import defpackage.dfny;
import defpackage.dfod;
import defpackage.dhic;
import defpackage.esyx;
import java.util.Collections;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
public class RichCardContainer {
    public static final dfny<Boolean> USE_REFACTORED_RICH_CARD_CONTAINER = dfod.a(145728364);
    private String extractedDescription;
    private String extractedTitle;

    @esyx
    public GeneralPurposeRichCard generalPurposeCard;

    @esyx
    public GeneralPurposeRichCardCarousel generalPurposeCardCarousel;
    private List<GeneralPurposeRichCard> generalPurposeCards;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean containsCarousel() {
        return this.generalPurposeCardCarousel != null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean containsStandaloneCard() {
        return this.generalPurposeCard != null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String getExtractedDescription() {
        return this.extractedDescription;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String getExtractedTitle() {
        return this.extractedTitle;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public List<GeneralPurposeRichCard> getGeneralPurposeCards() {
        cqaz.m(this.generalPurposeCards, "General purpose cards were requested but none were present.");
        List<GeneralPurposeRichCard> list = this.generalPurposeCards;
        return list == null ? Collections.EMPTY_LIST : list;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public GeneralPurposeRichCard getStandaloneCard() {
        if (((Boolean) USE_REFACTORED_RICH_CARD_CONTAINER.a()).booleanValue()) {
            if (containsStandaloneCard()) {
                return this.generalPurposeCard;
            }
            throw new IllegalStateException("There is no standalone card to return.");
        }
        List<GeneralPurposeRichCard> list = this.generalPurposeCards;
        if (list == null || list.size() <= 0) {
            throw new IllegalStateException("there is no card to return");
        }
        return this.generalPurposeCards.get(0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean hasGeneralPurposeCard() {
        return !dhic.a(this.generalPurposeCards);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setExtractedDescription(String str) {
        this.extractedDescription = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setExtractedTitle(String str) {
        this.extractedTitle = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setGeneralPurposeCards(List<GeneralPurposeRichCard> list) {
        this.generalPurposeCards = list;
    }
}
