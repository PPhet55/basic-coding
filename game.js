const symbols = ['🍎','🍎','🍌','🍌','🍇','🍇','🍒','🍒'];
symbols.sort(() => 0.5 - Math.random());

const board = document.getElementById('gameBoard');

let firstCard = null;
let secondCard = null;
let lockBoard = false;

// สร้างไพ่
symbols.forEach(symbol => {
  const card = document.createElement('div');
  card.classList.add('card');
  card.dataset.symbol = symbol;

  card.addEventListener('click', () => {
    if (lockBoard || card === firstCard || card.classList.contains('matched')) return;

    card.classList.add('open');
    card.textContent = card.dataset.symbol;

    if (!firstCard) {
      firstCard = card;
      return;
    }

    secondCard = card;
    lockBoard = true;

    if (firstCard.dataset.symbol === secondCard.dataset.symbol) {
      firstCard.classList.add('matched');
      secondCard.classList.add('matched');
      resetTurn();
    } else {
      setTimeout(() => {
        firstCard.classList.remove('open');
        secondCard.classList.remove('open');
        firstCard.textContent = '';
        secondCard.textContent = '';
        resetTurn();
      }, 1000);
    }
  });

  board.appendChild(card);
});

function resetTurn() {
  firstCard = null;
  secondCard = null;
  lockBoard = false;
}
