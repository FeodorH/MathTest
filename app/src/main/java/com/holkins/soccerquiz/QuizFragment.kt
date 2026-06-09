package com.holkins.soccerquiz

import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import androidx.navigation.Navigation
import androidx.navigation.findNavController
import androidx.navigation.fragment.findNavController
import androidx.navigation.ui.NavigationUI
import com.holkins.soccerquiz.databinding.FragmentQuizBinding

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
//private const val ARG_PARAM1 = "param1"
//private const val ARG_PARAM2 = "param2"
//²²²²²

/**
 * A simple [Fragment] subclass.
 * Use the [QuizFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class QuizFragment : Fragment() {

    private val quizItems: MutableList<QuizItem> = mutableListOf(
        QuizItem("(2x + 7)² = (2x - 1)²", listOf("−1.5", "-3", "1.5")),
        QuizItem("(x-6)² = -24x", listOf("-6", "-3", "2")),
        QuizItem("(x²)/3 = 16,1/3 \n В ответе запишите меньший из корней.", listOf("-7", "7", "3")),
        QuizItem("x² - 17x + 72 = 0 \n В ответе запишите меньший из корней.", listOf("8", "4", "-4")),
        QuizItem("x² + 9 = (x+9)^2", listOf("-4", "-2", "2")),
        QuizItem("(x-1)^3 = -8", listOf("-1", "1", "-2")),
        QuizItem("(x-1)^3 = 8", listOf("3", "1", "-1")),
        QuizItem("4х² — 11х — 3 = 0", listOf("3", "-1", "2")),
        QuizItem("2х² + 5х - 3 = 0 \n В ответе запишите меньший из корней.", listOf("-3", "0.5", "-6")),
        QuizItem("х²(х+1)(х+1)=0 \n сумма этих корней равна ...", listOf("1", "18", "9")),
        QuizItem("х² + 4х + 7 = 0 \n В ответе запишите меньший из корней.", listOf("нет корней", "-1", "0")),
        QuizItem("Произведение корней уравнения 3x² + 8x — 4 = 0 равно ...", listOf("-4/3", "8/3", "-8/3")),
        QuizItem("2х² — 11х + 5 = 0", listOf("5", "-1", "-5")),
        QuizItem("х² + 2х - 3 = 0 \n В ответе запишите меньший из корней.", listOf("-3", "3", "нет корней")),
        QuizItem("х² - 5х + 6 = 0 \n сумма этих корней равна ...", listOf("5", "-5", "-1")),
        QuizItem("4x² - 11x - 3 = 0", listOf("3", "-2", "5")),
        QuizItem("7x² - 19x + 4 = 0 \n сумма этих корней равна ...", listOf("19/7", "4/7", "-4/7")),
        QuizItem("x²(x+3) - 4(x+3) = 0 \n сумма этих корней в квадрате равна ...", listOf("17", "3", "9")),
        QuizItem("5x² - x + 1 = 0", listOf("нет корней", "1", "5")),
        QuizItem("x²(x-4) - (x-4) = 0 \n сумма этих корней равна ...", listOf("18", "4", "16")),
        QuizItem("7х² — 19х + 4 = 0 \n сумма этих корней равна ...", listOf("19/7", "нет корней", "-4/7")))

    lateinit var currentQuizItem:QuizItem
    lateinit var answers:MutableList<String>
    private var quizItemIndex = 0
    private val numberOfQestions = 5



    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val binding = DataBindingUtil.inflate<FragmentQuizBinding>(inflater,R.layout.fragment_quiz,container,false)

        getRandomQuizItem()

        binding.quizFragment=this

        binding.passButton.setOnClickListener{view :View -> val selectedCheckboxId = binding.quizRadioGroup.checkedRadioButtonId

        if (selectedCheckboxId != -1){
            var answerIndex = 0
            when (selectedCheckboxId ){
                R.id.radioButton1 -> answerIndex = 0
                R.id.radioButton2 -> answerIndex = 1
                R.id.radioButton3 -> answerIndex = 2
            }


            if (answers[answerIndex] == currentQuizItem.answerList[0]){

                quizItemIndex++

                if (quizItemIndex < numberOfQestions){

                    setNewQuizItem()
                    binding.invalidateAll()

                }
                else{
                    //Go to goal fragment
                    view.findNavController().navigate(R.id.action_quizFragment_to_goalFragment)
                }

            }else{
                //Go to miss fragment
                view.findNavController().navigate(R.id.action_quizFragment_to_missFragment)
            }

        }
    }

        (activity as AppCompatActivity).supportActionBar?.title = "MathTest"

        setHasOptionsMenu(true)

        return binding.root
    }

    override fun onCreateOptionsMenu(menu: Menu, inflater: MenuInflater) {
        super.onCreateOptionsMenu(menu, inflater)
        inflater.inflate(R.menu.main_menu,menu)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return NavigationUI.onNavDestinationSelected(item,requireView().findNavController()) || super.onOptionsItemSelected(item)
    }

    private fun getRandomQuizItem(){
        quizItems.shuffle()
        quizItemIndex = 0
        setNewQuizItem()

    }

    fun setNewQuizItem (){
        currentQuizItem = quizItems[quizItemIndex]
        answers = currentQuizItem.answerList.toMutableList()
        answers.shuffle()
    }

}