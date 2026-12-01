package org.telegram.ui;

import android.content.Context;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.ActionBar;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.Theme;

public class KentGramSettingsActivity extends BaseFragment {
    @Override
    protected boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public View createView(Context context) {
        simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        simpleActionBar.setTitle(LocaleController.getString(R.string.KentGramSettings));
        simpleActionBar.setActionBarMenuOnItemClick(new ActionBar.ActionBarMenuOnItemClick() {
            @Override
            public void onItemClick(int id) {
                if (id == -1) finishFragment();
            }
        });

        ScrollView scroll = new ScrollView(context);
        scroll.setFillViewport(true);
        LinearLayout content = new LinearLayout(context);
        content.setOrientation(LinearLayout.VERTICAL);
        content.setPadding(AndroidUtilities.dp(16), AndroidUtilities.dp(12), AndroidUtilities.dp(16), AndroidUtilities.dp(24));
        scroll.addView(content, new ScrollView.LayoutParams(-1, -2));

        TextView intro = new TextView(context);
        intro.setText(LocaleController.getString(R.string.KentGramSettingsSubtitle));
        intro.setTextSize(14);
        intro.setTextColor(Theme.getColor(Theme.key_windowBackgroundWhiteGrayText));
        intro.setPadding(AndroidUtilities.dp(4), AndroidUtilities.dp(8), AndroidUtilities.dp(4), AndroidUtilities.dp(16));
        content.addView(intro, new LinearLayout.LayoutParams(-1, -2));

        addRow(context, content, R.string.KentGramID, v -> presentFragment(new KentGramFeaturesActivity(KentGramFeaturesActivity.SECTION_ID)));
        addRow(context, content, R.string.KentGramNFT, v -> presentFragment(new KentGramFeaturesActivity(KentGramFeaturesActivity.SECTION_NFT)));
        addRow(context, content, R.string.KentGramLabs, v -> presentFragment(new KentGramFeaturesActivity(KentGramFeaturesActivity.SECTION_LABS)));
        addRow(context, content, R.string.KentGramThemes, v -> presentFragment(new KentGramFeaturesActivity(KentGramFeaturesActivity.SECTION_THEMES)));
        addRow(context, content, R.string.KentGramBadges, v -> presentFragment(new KentGramFeaturesActivity(KentGramFeaturesActivity.SECTION_BADGES)));
        addRow(context, content, R.string.KentGramCommunity, v -> presentFragment(new KentGramFeaturesActivity(KentGramFeaturesActivity.SECTION_COMMUNITY)));
        addRow(context, content, R.string.KentGramControl, v -> presentFragment(new KentGramFeaturesActivity(KentGramFeaturesActivity.SECTION_CONTROL)));
        addRow(context, content, R.string.KentGramUpdates, v -> presentFragment(new KentGramFeaturesActivity(KentGramFeaturesActivity.SECTION_UPDATES)));
        addRow(context, content, R.string.KentGramAppearance, v -> presentFragment(new ThemeActivity(ThemeActivity.THEME_TYPE_BASIC)));
        addRow(context, content, R.string.KentGramChats, v -> presentFragment(new FiltersSetupActivity()));
        addRow(context, content, R.string.KentGramNotifications, v -> presentFragment(new NotificationsSettingsActivity()));
        addRow(context, content, R.string.KentGramPrivacy, v -> presentFragment(new PrivacySettingsActivity()));
        addRow(context, content, R.string.KentGramStorage, v -> presentFragment(new DataSettingsActivity()));
        addRow(context, content, R.string.KentGramPower, v -> presentFragment(new LiteModeSettingsActivity()));
        addRow(context, content, R.string.KentGramLanguage, v -> presentFragment(new LanguageSelectActivity()));

        fragmentView = scroll;
        return fragmentView;
    }

    private void addRow(Context context, LinearLayout parent, int titleRes, View.OnClickListener listener) {
        TextView row = new TextView(context);
        row.setText(LocaleController.getString(titleRes));
        row.setTextSize(16);
        row.setGravity(Gravity.CENTER_VERTICAL);
        row.setTextColor(Theme.getColor(Theme.key_windowBackgroundWhiteBlackText));
        row.setPadding(AndroidUtilities.dp(16), 0, AndroidUtilities.dp(16), 0);
        row.setBackground(Theme.createSelectorDrawable(Theme.getColor(Theme.key_listSelector)));
        parent.addView(row, new LinearLayout.LayoutParams(-1, AndroidUtilities.dp(54)));
        row.setOnClickListener(listener);
        View divider = new View(context);
        divider.setBackgroundColor(Theme.getColor(Theme.key_divider));
        parent.addView(divider, new LinearLayout.LayoutParams(-1, AndroidUtilities.dp(1)));
    }
}