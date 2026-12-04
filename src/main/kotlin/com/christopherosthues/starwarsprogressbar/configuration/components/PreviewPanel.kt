package com.christopherosthues.starwarsprogressbar.configuration.components

import com.christopherosthues.starwarsprogressbar.StarWarsBundle
import com.christopherosthues.starwarsprogressbar.configuration.ENABLE_LIGHTSABER_VARIANTS_EVENT
import com.christopherosthues.starwarsprogressbar.configuration.LANGUAGE_EVENT
import com.christopherosthues.starwarsprogressbar.configuration.StarWarsState
import com.christopherosthues.starwarsprogressbar.constants.BundleConstants
import com.christopherosthues.starwarsprogressbar.models.StarWarsEntity
import com.christopherosthues.starwarsprogressbar.selectors.StarWarsSelector
import com.christopherosthues.starwarsprogressbar.ui.StarWarsProgressBarUI
import com.intellij.icons.AllIcons
import com.intellij.openapi.ui.LabeledComponent
import com.intellij.ui.components.JBSlider
import com.intellij.util.ui.JBUI
import java.awt.BorderLayout
import java.awt.Dimension
import java.awt.GridBagConstraints
import java.awt.GridBagLayout
import javax.swing.JButton
import javax.swing.JComponent
import javax.swing.JPanel
import javax.swing.JProgressBar

private const val HORIZONTAL_GAP = 10
private const val MINIMUM_PREVIEW_WIDTH = 10
private const val MAXIMUM_PREVIEW_WIDTH = 750

internal class PreviewPanel(private val starWarsState: StarWarsState) :
    JTitledPanel(StarWarsBundle.message(BundleConstants.PREVIEW_TITLE)) {
    private var determinateProgressBarContainer: LabeledComponent<JComponent>
    private var determinateProgressBar: JProgressBar
    private val determinateProgressBarUI: StarWarsProgressBarUI = StarWarsProgressBarUI { starWarsState }
    private var indeterminateProgressBarContainer: LabeledComponent<JComponent>
    private var indeterminateProgressBar: JProgressBar
    private val indeterminateProgressBarUI: StarWarsProgressBarUI = StarWarsProgressBarUI { starWarsState }

    private lateinit var progressBarPanel: JPanel
    private val widthSlider = JBSlider(MINIMUM_PREVIEW_WIDTH, MAXIMUM_PREVIEW_WIDTH, MAXIMUM_PREVIEW_WIDTH)

    init {
        progressBarPanel = JPanel(GridBagLayout())
        layout = GridBagLayout()

        val previewButton = JButton(AllIcons.Actions.Refresh)
        previewButton.addActionListener {
            setProgressBarUI(starWarsState.vehiclesEnabled, starWarsState.lightsabersEnabled)
        }
        val gridBagConstraints = GridBagConstraints()
        gridBagConstraints.fill = GridBagConstraints.NONE
        gridBagConstraints.anchor = GridBagConstraints.EAST
        add(previewButton, gridBagConstraints)

        val max = 100
        val currentValue = 50
        determinateProgressBar = JProgressBar(0, max)
        determinateProgressBar.isIndeterminate = false
        determinateProgressBar.value = currentValue
        determinateProgressBar.ui = determinateProgressBarUI

        indeterminateProgressBar = JProgressBar()
        indeterminateProgressBar.isIndeterminate = true
        indeterminateProgressBar.ui = indeterminateProgressBarUI

        setProgressBarUI(null, null)

        determinateProgressBarContainer = LabeledComponent.create(
            determinateProgressBar,
            StarWarsBundle.message(BundleConstants.DETERMINATE),
            BorderLayout.NORTH,
        )
        progressBarPanel.add(determinateProgressBarContainer, createCellConstraints(0, 0))

        indeterminateProgressBarContainer = LabeledComponent.create(
            indeterminateProgressBar,
            StarWarsBundle.message(BundleConstants.INDETERMINATE),
            BorderLayout.NORTH,
        )
        progressBarPanel.add(indeterminateProgressBarContainer, createCellConstraints(1, 0))

        val determinateSlider = JBSlider(0, 100, 50)
        determinateSlider.addChangeListener {
            determinateProgressBar.value = determinateSlider.value
        }
        progressBarPanel.add(determinateSlider, createCellConstraints(0, 1))

        widthSlider.addChangeListener { updatePreviewWidth() }
        progressBarPanel.add(widthSlider, createCellConstraints(1, 1))

        updatePreviewWidth()

        val gridBagConstraints2 = GridBagConstraints()
        gridBagConstraints2.gridy = 1
        gridBagConstraints2.fill = GridBagConstraints.HORIZONTAL
        gridBagConstraints2.weightx = 1.0
        gridBagConstraints2.weighty = 1.0
        gridBagConstraints2.anchor = GridBagConstraints.EAST
        add(progressBarPanel, gridBagConstraints2)
    }

    private fun createCellConstraints(column: Int, row: Int): GridBagConstraints {
        val constraints = GridBagConstraints()
        constraints.gridx = column
        constraints.gridy = row
        constraints.fill = if (row == 0) GridBagConstraints.NONE else GridBagConstraints.HORIZONTAL
        constraints.anchor = if (row == 0) GridBagConstraints.WEST else GridBagConstraints.CENTER
        constraints.weightx = 1.0
        constraints.insets = if (column == 1) JBUI.insetsLeft(HORIZONTAL_GAP) else JBUI.emptyInsets()
        return constraints
    }

    private fun updatePreviewWidth() {
        val width = widthSlider.value
        val determinateHeight = determinateProgressBarContainer.preferredSize.height
        val indeterminateHeight = indeterminateProgressBarContainer.preferredSize.height
        determinateProgressBarContainer.preferredSize = Dimension(width, determinateHeight)
        indeterminateProgressBarContainer.preferredSize = Dimension(width, indeterminateHeight)
        progressBarPanel.revalidate()
    }

    private fun setProgressBarUI(enabledVehicles: Map<String, Boolean>?, enabledLightsabers: Map<String, Boolean>?) {
        setProgressBarUI(
            selectEntity(enabledVehicles, enabledLightsabers, false),
            selectEntity(enabledVehicles, enabledLightsabers, true),
        )
    }

    private fun setProgressBarUI(determinateEntity: StarWarsEntity, indeterminateEntity: StarWarsEntity) {
        determinateProgressBarUI.setEntity(determinateEntity)
        indeterminateProgressBarUI.setEntity(indeterminateEntity)
    }

    private fun selectEntity(
        enabledVehicles: Map<String, Boolean>?,
        enabledLightsabers: Map<String, Boolean>?,
        isIndeterminate: Boolean,
    ): StarWarsEntity = StarWarsSelector.selectEntity(
        enabledVehicles,
        enabledLightsabers,
        starWarsState.enableNew,
        starWarsState.determinateOrderSelector!!,
        starWarsState.indeterminateOrderSelector!!,
        isIndeterminate,
        starWarsState.determinateEntitySelector!!,
        starWarsState.indeterminateEntitySelector!!,
    )

    fun selectEntity(starWarsEntity: StarWarsEntity) {
        setProgressBarUI(starWarsEntity, starWarsEntity)
    }

    fun repaintProgressBar() {
        determinateProgressBar.repaint()
        indeterminateProgressBar.repaint()
    }

    fun addPropertyChangeListener(uiOptionsPanel: UiOptionsPanel) {
        uiOptionsPanel.addPropertyChangeListener(LANGUAGE_EVENT) {
            title = StarWarsBundle.message(BundleConstants.PREVIEW_TITLE)
            determinateProgressBarContainer.text = StarWarsBundle.message(BundleConstants.DETERMINATE)
            indeterminateProgressBarContainer.text = StarWarsBundle.message(BundleConstants.INDETERMINATE)
        }
        uiOptionsPanel.addPropertyChangeListener(ENABLE_LIGHTSABER_VARIANTS_EVENT) {
            // Re-select entities to pick new variant when toggle changes
            setProgressBarUI(starWarsState.vehiclesEnabled, starWarsState.lightsabersEnabled)
        }
    }

    fun updateUI(starWarsState: StarWarsState) {
        setProgressBarUI(
            starWarsState.vehiclesEnabled,
            starWarsState.lightsabersEnabled,
        )
    }

    // New API: set determinate/indeterminate preview entity individually
    fun setDeterminateEntity(starWarsEntity: StarWarsEntity) {
        determinateProgressBarUI.setEntity(starWarsEntity)
        determinateProgressBar.repaint()
    }

    fun setIndeterminateEntity(starWarsEntity: StarWarsEntity) {
        indeterminateProgressBarUI.setEntity(starWarsEntity)
        indeterminateProgressBar.repaint()
    }
}
